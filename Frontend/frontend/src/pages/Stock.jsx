// src/pages/Stock.jsx
import React, { useEffect, useState } from "react";
import api from "../api/api.js";

const Stock = () => {
  const [stock, setStock] = useState([]);
  const [showStockTable, setShowStockTable] = useState(false);

  const [form, setForm] = useState({
    productId: "",
    quantity: "",
    warehouseId: "",
  });

  const [availabilityProductId, setAvailabilityProductId] = useState("");
  const [availability, setAvailability] = useState([]);

  const loadStock = async () => {
    try {
      const res = await api.get("/warehouse/stock");
      setStock(res.data);
    } catch (e) {
      console.error("Stock load failed", e);
    }
  };

  useEffect(() => {
    loadStock();
  }, []);

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const addStock = async (e) => {
    e.preventDefault();
    try {
      await api.post("/warehouse/stock", {
        productId: form.productId,
        quantity: Number(form.quantity),
        warehouse: { id: Number(form.warehouseId) },
      });
      setForm({ productId: "", quantity: "", warehouseId: "" });
      loadStock();
    } catch (e) {
      console.error("Add stock failed", e);
    }
  };

  const deleteStock = async (id) => {
    if (!window.confirm("Delete stock entry?")) return;
    try {
      await api.delete(`/warehouse/stock/${id}`);
      loadStock();
    } catch (e) {
      console.error("Stock delete failed", e);
    }
  };

  const checkAvailability = async () => {
    if (!availabilityProductId) return;
    try {
      const res = await api.get(
        `/warehouse/availability/${availabilityProductId}`
      );
      setAvailability(res.data);
    } catch {
      setAvailability([]);
    }
  };

  return (
    <div className="space-y-6">
      <h2 className="text-2xl font-semibold">Stock</h2>

      {/* Add Stock */}
      <div className="bg-white p-4 rounded-xl shadow-sm">
        <h3 className="font-semibold text-lg">Add / Increase Stock</h3>

        <form
          className="grid grid-cols-1 md:grid-cols-4 gap-3 mt-3"
          onSubmit={addStock}
        >
          <input
            name="productId"
            value={form.productId}
            onChange={handleChange}
            placeholder="Product ID"
            className="border px-3 py-2 rounded-lg"
          />
          <input
            name="quantity"
            type="number"
            value={form.quantity}
            onChange={handleChange}
            placeholder="Quantity"
            className="border px-3 py-2 rounded-lg"
          />
          <input
            name="warehouseId"
            type="number"
            value={form.warehouseId}
            onChange={handleChange}
            placeholder="Warehouse ID"
            className="border px-3 py-2 rounded-lg"
          />

          <button className="bg-blue-600 text-white px-4 py-2 rounded-lg">
            Add Stock
          </button>
        </form>
      </div>

      {/* Show All Button */}
      <button
        onClick={() => setShowStockTable(!showStockTable)}
        className="bg-slate-900 text-white px-4 py-2 rounded-lg"
      >
        {showStockTable ? "Hide All Stock Entries" : "Show All Stock Entries"}
      </button>

      {/* TABLE */}
      {showStockTable && (
        <div className="bg-white p-4 rounded-xl shadow-sm">
          <h3 className="font-semibold text-lg mb-3">All Stock Entries</h3>

          <div className="overflow-x-auto">
            <table className="min-w-full text-sm">
              <thead className="bg-slate-100 border-b">
                <tr>
                  <th className="px-3 py-2">ID</th>
                  <th className="px-3 py-2">Product ID</th>
                  <th className="px-3 py-2">Quantity</th>
                  <th className="px-3 py-2">Warehouse</th>
                  <th className="px-3 py-2">Actions</th>
                </tr>
              </thead>
              <tbody>
                {stock.map((s) => (
                  <tr key={s.id} className="border-b">
                    <td className="px-3 py-2">{s.id}</td>
                    <td className="px-3 py-2">{s.productId}</td>
                    <td className="px-3 py-2">{s.quantity}</td>
                    <td className="px-3 py-2">
                      {s.warehouse?.name} (ID {s.warehouse?.id})
                    </td>
                    <td className="px-3 py-2">
                      <button
                        onClick={() => deleteStock(s.id)}
                        className="bg-red-600 text-white px-3 py-1 rounded-lg text-xs"
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}

                {stock.length === 0 && (
                  <tr>
                    <td colSpan="5" className="text-center py-4 text-slate-500">
                      No stock entries yet.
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

export default Stock;
