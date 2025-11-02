import React, { useState } from "react";

const WebsiteForm = ({ onAddWebsite }) => {
  const [formData, setFormData] = useState({
    name: "",
    url: "",
    pattern: "",
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (!formData.url.trim()) {
      alert("Please enter a website URL");
      return;
    }
    onAddWebsite(formData);
    setFormData({ name: "", url: "", pattern: "" });
  };

  return (
    <div className="p-4 bg-white rounded-2xl shadow-md max-w-md mx-auto">
      <h2 className="text-xl font-semibold mb-3 text-center">
        Add Website to Scrape
      </h2>
      <form onSubmit={handleSubmit} className="space-y-3">
        <input
          type="text"
          name="name"
          placeholder="Website Name"
          value={formData.name}
          onChange={handleChange}
          className="w-full p-2 border rounded-lg"
        />
        <input
          type="text"
          name="url"
          placeholder="Website URL"
          value={formData.url}
          onChange={handleChange}
          className="w-full p-2 border rounded-lg"
        />
        <input
          type="text"
          name="pattern"
          placeholder="CSS Selector (e.g. .headline)"
          value={formData.pattern}
          onChange={handleChange}
          className="w-full p-2 border rounded-lg"
        />
        <button
          type="submit"
          className="w-full bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700"
        >
          Add Website
        </button>
      </form>
    </div>
  );
};

export default WebsiteForm;
