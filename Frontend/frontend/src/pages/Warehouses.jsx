// src/pages/Warehouses.jsx
import React, { useEffect, useState } from "react";
import api from "../api/api.js";

const Warehouses = () => {
  const [warehouses, setWarehouses] = useState([]);
  const [form, setForm] = useState({
    name: "",
    city: "",
    state: "",
    status: "active",
  });
  const [editingId, setEditingId] = useState(null);
  const [showTable, setShowTable] = useState(false);

  const loadWarehouses = async () => {
    try {
      const res = await api.get("/warehouse/all");
      setWarehouses(res.data);
    } catch (e) {
      console.error("Failed loading warehouses", e);
    }
  };

  useEffect(() => {
    loadWarehouses();
  }, []);

  const handleChange = (e) =>
    setForm((f) => ({ ...f, [e.target.name]: e.target.value }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingId) {
        await api.put(`/warehouse/update/${editingId}`, form);
      } else {
        await api.post("/warehouse/add", form);
      }
      setForm({ name: "", city: "", state: "", status: "active" });
      setEditingId(null);
      loadWarehouses();
    } catch (e) {
      console.error("Failed saving warehouse", e);
    }
  };

  const handleEdit = (w) => {
    setEditingId(w.id);
    setForm({
      name: w.name,
      city: w.city,
      state: w.state,
      status: w.status,
    });
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this warehouse?")) return;
    try {
      await api.delete(`/warehouse/${id}`);
      loadWarehouses();
    } catch (e) {
      console.error("Delete failed", e);
    }
  };

  return (
    <div className="space-y-6">

      <h2 className="text-2xl font-semibold">Warehouses</h2>

      {/* FORM */}
      <div className="bg-white p-4 rounded-xl shadow-sm">
        <h3 className="font-semibold text-lg">
          {editingId ? "Edit Warehouse" : "Add Warehouse"}
        </h3>

        <form
          className="grid grid-cols-1 md:grid-cols-4 gap-3 mt-3"
          onSubmit={handleSubmit}
        >
          <input
            name="name"
            value={form.name}
            onChange={handleChange}
            placeholder="Name"
            className="border px-3 py-2 rounded-lg"
          />
          <input
            name="city"
            value={form.city}
            onChange={handleChange}
            placeholder="City"
            className="border px-3 py-2 rounded-lg"
          />
          <input
            name="state"
            value={form.state}
            onChange={handleChange}
            placeholder="State"
            className="border px-3 py-2 rounded-lg"
          />
          <select
            name="status"
            value={form.status}
            onChange={handleChange}
            className="border px-3 py-2 rounded-lg"
          >
            <option value="active">Active</option>
            <option value="inactive">Inactive</option>
          </select>

          <div className="md:col-span-4 flex gap-3">
            <button
              type="submit"
              className="bg-blue-600 text-white px-4 py-2 rounded-lg"
            >
              {editingId ? "Update" : "Add"}
            </button>
            {editingId && (
              <button
                type="button"
                className="bg-gray-300 px-4 py-2 rounded-lg"
                onClick={() => {
                  setEditingId(null);
                  setForm({
                    name: "",
                    city: "",
                    state: "",
                    status: "active",
                  });
                }}
              >
                Cancel
              </button>
            )}
          </div>
        </form>
      </div>

      {/* SHOW ALL BUTTON */}
      <button
        onClick={() => setShowTable(!showTable)}
        className="bg-slate-900 text-white px-4 py-2 rounded-lg"
      >
        {showTable ? "Hide All Warehouses" : "Show All Warehouses"}
      </button>

      {/* TABLE */}
      {showTable && (
        <div className="bg-white p-4 rounded-xl shadow-sm">
          <h3 className="font-semibold text-lg mb-3">All Warehouses</h3>

          <div className="overflow-x-auto">
            <table className="min-w-full text-sm">
              <thead className="bg-slate-100 border-b">
                <tr>
                  <th className="px-3 py-2">ID</th>
                  <th className="px-3 py-2">Name</th>
                  <th className="px-3 py-2">City</th>
                  <th className="px-3 py-2">State</th>
                  <th className="px-3 py-2">Status</th>
                  <th className="px-3 py-2">Actions</th>
                </tr>
              </thead>
              <tbody>
                {warehouses.map((w) => (
                  <tr key={w.id} className="border-b">
                    <td className="px-3 py-2">{w.id}</td>
                    <td className="px-3 py-2">{w.name}</td>
                    <td className="px-3 py-2">{w.city}</td>
                    <td className="px-3 py-2">{w.state}</td>
                    <td className="px-3 py-2">
                      {w.status === "active" ? (
                        <span className="bg-green-200 text-green-800 px-2 py-1 rounded">
                          Active
                        </span>
                      ) : (
                        <span className="bg-gray-200 text-gray-800 px-2 py-1 rounded">
                          Inactive
                        </span>
                      )}
                    </td>
                    <td className="px-3 py-2 space-x-2">
                      <button
                        onClick={() => handleEdit(w)}
                        className="bg-gray-200 px-3 py-1 rounded-lg"
                      >
                        Edit
                      </button>
                      <button
                        onClick={() => handleDelete(w.id)}
                        className="bg-red-600 text-white px-3 py-1 rounded-lg"
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
                {warehouses.length === 0 && (
                  <tr>
                    <td colSpan="6" className="text-center py-4 text-slate-500">
                      No warehouses yet.
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>
      )}
    </div>
  );
};

export default Warehouses;
