// src/pages/Dashboard.jsx
import React, { useEffect, useState } from "react";
import api from "../api/api.js";

const Dashboard = () => {
  const [stats, setStats] = useState({
    warehouses: 0,
    stockEntries: 0,
    orders: 0,
  });
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const loadStats = async () => {
      try {
        const [whRes, stockRes, orderRes] = await Promise.all([
          api.get("/warehouse/all"),
          api.get("/warehouse/stock"),
          api.get("/orders/all"),
        ]);
        setStats({
          warehouses: whRes.data.length,
          stockEntries: stockRes.data.length,
          orders: orderRes.data.length,
        });
      } catch (e) {
        console.error("Failed loading dashboard stats", e);
      } finally {
        setLoading(false);
      }
    };
    loadStats();
  }, []);

  return (
    <div className="space-y-6">
      <h2 className="text-2xl font-semibold text-slate-800">Dashboard</h2>

      {loading ? (
        <div className="text-slate-500 text-sm">Loading stats...</div>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
          <StatCard
            title="Warehouses"
            value={stats.warehouses}
            subtitle="Registered locations"
          />
          <StatCard
            title="Stock Entries"
            value={stats.stockEntries}
            subtitle="Product-warehouse combinations"
          />
          <StatCard
            title="Orders"
            value={stats.orders}
            subtitle="Total orders in the system"
          />
        </div>
      )}

      <div className="bg-white rounded-xl shadow-sm p-4">
        <h3 className="text-lg font-semibold text-slate-800 mb-2">
          Microservice Flow (for demo)
        </h3>
        <p className="text-sm text-slate-600 leading-relaxed">
          When you create an order from the Orders page, the Order Service
          sends a request via the API Gateway to the Orchestration Service.
          The Orchestration Service fetches product availability from the
          Warehouse Service, selects the warehouse with the highest available
          quantity, reduces the stock there, and returns the warehouse
          allocation and status back to the Order Service, which updates the
          order record.
        </p>
      </div>
    </div>
  );
};

const StatCard = ({ title, value, subtitle }) => (
  <div className="bg-white rounded-xl shadow-sm p-4 flex flex-col">
    <span className="text-xs text-slate-500 uppercase tracking-wide">
      {title}
    </span>
    <span className="mt-2 text-3xl font-bold text-slate-800">{value}</span>
    <span className="mt-1 text-xs text-slate-500">{subtitle}</span>
  </div>
);

export default Dashboard;
