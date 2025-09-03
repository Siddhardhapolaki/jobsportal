import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import "../pagestyles/home.css";

const Home = () => {
  const [companies, setCompanies] = useState([]);
  const [jobs, setJobs] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/companies")
      .then((res) => res.json())
      .then((data) => setCompanies(data.slice(0, 6))) // top 6 companies
      .catch(console.error);

    fetch("http://localhost:8080/api/jobs")
      .then((res) => res.json())
      .then((data) => setJobs(data.slice(0, 5))) // latest 5 jobs
      .catch(console.error);
  }, []);

  return (
    <div className="home-container">
      {/* Hero Section */}
      <section className="hero">
        <h1>Find Your Dream Job Today!</h1>
        <p>Explore thousands of jobs from top companies.</p>
        <div className="hero-buttons">
          <Link to="/jobs" className="btn">View Jobs</Link>
          <Link to="/login" className="btn secondary">Sign In</Link>
        </div>
      </section>

      {/* Featured Companies */}
      <section className="featured-companies">
        <h2>Top Companies</h2>
        <div className="companies-grid">
          {companies.map((c) => (
            <div key={c.id} className="company-card">
              <img src={c.logoUrl} alt={c.name} />
              <p>{c.name}</p>
            </div>
          ))}
        </div>
      </section>

      {/* Featured Jobs */}
      <section className="featured-jobs">
        <h2>Latest Jobs</h2>
        <div className="jobs-grid">
          {jobs.map((job) => (
            <div key={job.id} className="job-card">
              <h3>{job.title}</h3>
              <p><strong>Company:</strong> {job.company}</p>
              <p><strong>Location:</strong> {job.location}</p>
              <Link to="/jobs" className="btn small">View & Apply</Link>
            </div>
          ))}
        </div>
      </section>
    </div>
  );
};

export default Home;

