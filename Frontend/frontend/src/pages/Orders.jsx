// src/pages/Orders.jsx
import React, { useEffect, useState } from "react";
import api from "../api/api.js";

const Orders = () => {
  const [orders, setOrders] = useState([]);
  const [showOrdersTable, setShowOrdersTable] = useState(false);

  const [form, setForm] = useState({
    productId: "",
    quantity: "",
    customerCity: "",
    customerState: "",
  });

  const loadOrders = async () => {
    try {
      const res = await api.get("/orders/all");
      setOrders(res.data);
    } catch (e) {
      console.error("Failed loading orders", e);
    }
  };

  useEffect(() => {
    loadOrders();
  }, []);

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const createOrder = async (e) => {
    e.preventDefault();
    try {
      const res = await api.post("/orders/create", {
        productId: form.productId,
        quantity: Number(form.quantity),
        customerCity: form.customerCity,
        customerState: form.customerState,
      });

      alert(
        `Order Created ✓\nWarehouse: ${res.data.allocatedWarehouse}\nStatus: ${res.data.status}`
      );

      setForm({
        productId: "",
        quantity: "",
        customerCity: "",
        customerState: "",
      });

      loadOrders();
    } catch (e) {
      console.error("Order failed", e);
      alert("Order creation failed.");
    }
  };

  const deleteOrder = async (id) => {
    if (!window.confirm("Delete this order?")) return;
    try {
      await api.delete(`/orders/delete/${id}`);
      loadOrders();
    } catch (e) {
      console.error("Delete failed", e);
    }
  };

  return (
    <div className="space-y-6">

      <h2 className="text-2xl font-semibold">Orders</h2>

      {/* Create Order */}
      <div className="bg-white p-4 rounded-xl shadow-sm">
        <h3 className="text-lg font-semibold">Create New Order</h3>

        <form
          className="grid grid-cols-1 md:grid-cols-4 gap-3 mt-3"
          onSubmit={createOrder}
        >
          <input
            name="productId"
            value={form.productId}
            onChange={handleChange}
            placeholder="Product ID"
            className="border px-3 py-2 rounded-lg"
            required
          />
          <input
            name="quantity"
            type="number"
            value={form.quantity}
            onChange={handleChange}
            placeholder="Quantity"
            className="border px-3 py-2 rounded-lg"
            required
          />
          <input
            name="customerCity"
            value={form.customerCity}
            onChange={handleChange}
            placeholder="City"
            className="border px-3 py-2 rounded-lg"
            required
          />
          <input
            name="customerState"
            value={form.customerState}
            onChange={handleChange}
            placeholder="State"
            className="border px-3 py-2 rounded-lg"
            required
          />

          <button className="md:col-span-4 bg-blue-600 text-white px-4 py-2 rounded-lg">
            Create Order
          </button>
        </form>
      </div>

      {/* Show Orders Button */}
      <button
        onClick={() => setShowOrdersTable(!showOrdersTable)}
        className="bg-slate-900 text-white px-4 py-2 rounded-lg"
      >
        {showOrdersTable ? "Hide All Orders" : "Show All Orders"}
      </button>

      {/* TABLE */}
      {showOrdersTable && (
        <div className="bg-white mt-3 p-4 rounded-xl shadow-sm">
          <h3 className="text-lg font-semibold mb-3">All Orders</h3>

          <div className="overflow-x-auto">
            <table className="min-w-full text-sm">
              <thead className="bg-slate-100 border-b">
                <tr>
                  <th className="px-3 py-2">ID</th>
                  <th className="px-3 py-2">Product</th>
                  <th className="px-3 py-2">Qty</th>
                  <th className="px-3 py-2">Customer</th>
                  <th className="px-3 py-2">Warehouse</th>
                  <th className="px-3 py-2">Status</th>
                  <th className="px-3 py-2">Actions</th>
                </tr>
              </thead>

              <tbody>
                {orders.map((o) => (
                  <tr key={o.id} className="border-b">
                    <td className="px-3 py-2">{o.id}</td>
                    <td className="px-3 py-2">{o.productId}</td>
                    <td className="px-3 py-2">{o.quantity}</td>
                    <td className="px-3 py-2">
                      {o.customerCity}, {o.customerState}
                    </td>
                    <td className="px-3 py-2">
                      {o.allocatedWarehouse || "—"}
                    </td>
                    <td className="px-3 py-2">
                      <span
                        className={`px-2 py-1 rounded text-xs ${
                          o.status === "ALLOCATED"
                            ? "bg-green-200 text-green-800"
                            : o.status === "OUT_OF_STOCK"
                            ? "bg-red-200 text-red-800"
                            : "bg-gray-200 text-gray-800"
                        }`}
                      >
                        {o.status}
                      </span>
                    </td>
                    <td className="px-3 py-2">
                      <button
                        onClick={() => deleteOrder(o.id)}
                        className="bg-red-600 text-white px-3 py-1 rounded-lg text-xs"
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}

                {orders.length === 0 && (
                  <tr>
                    <td colSpan="7" className="text-center py-4 text-slate-500">
                      No orders yet.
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

export default Orders;
