import React from "react";
import WebsiteForm from "../components/WebsiteForm";
import WebsiteList from "../components/WebsiteList";

const Dashboard = () => {
  return (
    <div className="min-h-screen bg-gray-100 py-10">
      <h1 className="text-3xl font-bold text-center mb-8">
        🌐 Web Scraper Dashboard
      </h1>
      <WebsiteForm />
      <WebsiteList />
    </div>
  );
};

export default Dashboard;
