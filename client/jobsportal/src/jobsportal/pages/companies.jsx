import React, { useEffect, useState } from "react";
import "../pagestyles/companies.css";

const Companies = () => {
  const [companies, setCompanies] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/companies")
      .then((res) => res.json())
      .then((data) => setCompanies(data))
      .catch((err) => console.error("Error fetching companies:", err));
  }, []);

  return (
    <div className="companies-container">
      <h2>Our Companies</h2>
      <div className="companies-grid">
        {companies.map((company) => (
          <div className="company-card" key={company.id}>
            <img src={company.logoUrl} alt={company.name} className="company-logo" />
            <h3>{company.name}</h3>
            <p><strong>Location:</strong> {company.location}</p>
            <p><strong>Industry:</strong> {company.industry}</p>
            <p>{company.description}</p>
            <p><strong>Employees:</strong> {company.employeesCount}</p>
            <p><strong>Jobs:</strong> {company.jobsCount}</p>
            <p><strong>Founded:</strong> {company.foundedYear}</p>
            <a href={company.websiteUrl} target="_blank" rel="noreferrer" className="visit-btn">
              Visit Website
            </a>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Companies;
