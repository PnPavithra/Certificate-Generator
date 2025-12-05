// src/SplashScreen.jsx
import { useEffect } from "react";
import { Warehouse } from "lucide-react";

export default function SplashScreen({ onFinish }) {
  useEffect(() => {
    const timer = setTimeout(() => {
      onFinish();
    }, 2000); // 2 seconds

    return () => clearTimeout(timer);
  }, [onFinish]);

  return (
    <div className="flex items-center justify-center h-screen bg-gradient-to-br from-blue-900 to-blue-600">
      <div className="text-center animate-fade-in">
        <Warehouse className="w-24 h-24 text-white mx-auto mb-6 animate-bounce" />
        <h1 className="text-3xl md:text-4xl font-extrabold text-white tracking-wide drop-shadow-lg">
          Distributed Warehouse Orchestration
        </h1>
        <p className="text-blue-100 mt-2 text-sm md:text-base">
          Optimizing orders across distributed warehouses
        </p>

        <div className="w-10 h-10 border-4 border-white border-t-transparent rounded-full mx-auto mt-6 animate-spin" />

        <p className="text-blue-100 mt-4 text-sm">Loading system...</p>
      </div>
    </div>
  );
}
