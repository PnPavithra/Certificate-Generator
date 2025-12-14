// src/pages/OrchestrationTest.jsx
import React, { useState } from "react";
import api from "../api/api.js";

const OrchestrationTest = () => {
  const [form, setForm] = useState({
    productId: "",
    quantity: "",
    customerCity: "",
    customerState: "",
  });
  const [result, setResult] = useState(null);

  const handleChange = (e) =>
    setForm((f) => ({ ...f, [e.target.name]: e.target.value }));

  const runOrchestration = async (e) => {
    e.preventDefault();
    try {
      const res = await api.post("/orchestration/assign", {
        productId: form.productId,
        quantity: Number(form.quantity),
        customerCity: form.customerCity,
        customerState: form.customerState,
      });
      setResult(res.data);
    } catch (e) {
      console.error("Failed calling orchestration", e);
      alert("Orchestration failed. Check console + backend logs.");
    }
  };

  return (
    <div className="space-y-6">
      <h2 className="text-2xl font-semibold text-slate-800">
        Orchestration Test (Direct)
      </h2>

      <div className="bg-white rounded-xl shadow-sm p-4 space-y-3">
        <h3 className="text-lg font-semibold text-slate-800">
          Call Orchestration Service
        </h3>
        <form
          className="grid grid-cols-1 md:grid-cols-4 gap-3"
          onSubmit={runOrchestration}
        >
          <input
            name="productId"
            value={form.productId}
            onChange={handleChange}
            placeholder="Product ID"
            className="border rounded-lg px-3 py-2 text-sm"
            required
          />
          <input
            name="quantity"
            value={form.quantity}
            onChange={handleChange}
            placeholder="Quantity"
            type="number"
            min="1"
            className="border rounded-lg px-3 py-2 text-sm"
            required
          />
          <input
            name="customerCity"
            value={form.customerCity}
            onChange={handleChange}
            placeholder="Customer City"
            className="border rounded-lg px-3 py-2 text-sm"
            required
          />
          <input
            name="customerState"
            value={form.customerState}
            onChange={handleChange}
            placeholder="Customer State"
            className="border rounded-lg px-3 py-2 text-sm"
            required
          />
          <div className="md:col-span-4">
            <button
              type="submit"
              className="px-4 py-2 rounded-lg bg-blue-600 text-white text-sm font-semibold"
            >
              Run Orchestration
            </button>
          </div>
        </form>
      </div>

      {result && (
        <div className="bg-white rounded-xl shadow-sm p-4">
          <h3 className="text-lg font-semibold text-slate-800 mb-2">
            Orchestration Result
          </h3>
          <p className="text-sm text-slate-700">
            <span className="font-semibold">Warehouse:</span>{" "}
            {result.warehouseName}
          </p>
          <p className="text-sm text-slate-700">
            <span className="font-semibold">Status:</span>{" "}
            {result.status}
          </p>
        </div>
      )}
    </div>
  );
};

export default OrchestrationTest;
