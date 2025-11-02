import React, { useEffect, useState } from "react";
import axios from "axios";

const WebsiteList = () => {
  const [websites, setWebsites] = useState([]);

  useEffect(() => {
    fetchWebsites();
  }, []);

  const fetchWebsites = async () => {
    const res = await axios.get("http://localhost:8080/api/websites");
    setWebsites(res.data);
  };

  const handleScrape = async (id) => {
    try {
      await axios.get(`http://localhost:8080/api/scrape/${id}`);
      alert("✅ Scraping triggered successfully!");
    } catch (err) {
      alert("❌ Error triggering scraper");
    }
  };

  const handleDelete = async (id) => {
    await axios.delete(`http://localhost:8080/api/websites/${id}`);
    fetchWebsites();
  };

  return (
    <div className="mt-10 max-w-3xl mx-auto bg-white p-6 rounded-lg shadow">
      <h2 className="text-2xl font-semibold mb-4">Saved Websites</h2>
      {websites.length === 0 ? (
        <p>No websites added yet.</p>
      ) : (
        <table className="w-full border">
          <thead>
            <tr className="bg-gray-200">
              <th className="p-2 border">Name</th>
              <th className="p-2 border">URL</th>
              <th className="p-2 border">Actions</th>
            </tr>
          </thead>
          <tbody>
            {websites.map((site) => (
              <tr key={site.id}>
                <td className="p-2 border">{site.name}</td>
                <td className="p-2 border">{site.url}</td>
                <td className="p-2 border text-center space-x-2">
                  <button
                    onClick={() => handleScrape(site.id)}
                    className="bg-blue-500 text-white px-3 py-1 rounded hover:bg-blue-600"
                  >
                    Scrape Now
                  </button>
                  <button
                    onClick={() => handleDelete(site.id)}
                    className="bg-red-500 text-white px-3 py-1 rounded hover:bg-red-600"
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default WebsiteList;
