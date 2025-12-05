// src/components/Layout.jsx
import React from "react";
import Sidebar from "./Sidebar.jsx";

const Layout = ({ children }) => {
  return (
    <div className="min-h-screen flex bg-slate-100">
      <Sidebar />
      <div className="flex-1 flex flex-col">
        <header className="h-16 flex items-center justify-between px-6 bg-white shadow-sm">
          <h1 className="text-lg md:text-xl font-semibold text-slate-800">
            Distributed Warehouse Orchestration Platform
          </h1>
          <span className="text-xs md:text-sm text-slate-500">
            API Gateway: <span className="font-mono">localhost:8080</span>
          </span>
        </header>
        <main className="flex-1 p-4 md:p-6">{children}</main>
      </div>
    </div>
  );
};

export default Layout;
