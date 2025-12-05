// src/components/Sidebar.jsx
import React from "react";
import { NavLink } from "react-router-dom";
import { Boxes, Package, ListChecks, Network } from "lucide-react";

const linkClasses = ({ isActive }) =>
  `flex items-center gap-2 px-4 py-2 rounded-lg text-sm font-medium transition ${
    isActive
      ? "bg-blue-600 text-white"
      : "text-slate-300 hover:bg-slate-800 hover:text-white"
  }`;

const Sidebar = () => {
  return (
    <aside className="w-60 bg-slate-900 text-slate-100 flex flex-col">
      <div className="h-16 flex items-center px-4 border-b border-slate-800">
        <Boxes className="w-6 h-6 text-blue-400 mr-2" />
        <span className="text-lg font-bold text-blue-400">
          Warehouse UI
        </span>
      </div>
      <nav className="flex-1 p-3 space-y-1">
        <NavLink to="/dashboard" className={linkClasses}>
          <Network className="w-4 h-4" />
          Dashboard
        </NavLink>
        <NavLink to="/warehouses" className={linkClasses}>
          <Package className="w-4 h-4" />
          Warehouses
        </NavLink>
        <NavLink to="/stock" className={linkClasses}>
          <ListChecks className="w-4 h-4" />
          Stock
        </NavLink>
        <NavLink to="/orders" className={linkClasses}>
          <Boxes className="w-4 h-4" />
          Orders
        </NavLink>
        <NavLink to="/orchestration-test" className={linkClasses}>
          <Network className="w-4 h-4" />
          Orchestration Test
        </NavLink>
      </nav>
      <div className="p-3 text-[11px] text-slate-500 border-t border-slate-800">
        Microservices: Eureka • Gateway • Warehouse • Order • Orchestration
      </div>
    </aside>
  );
};

export default Sidebar;
