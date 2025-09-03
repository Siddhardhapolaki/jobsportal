import React, { useEffect, useState } from "react";
import "../pagestyles/jobs.css";

const Jobs = () => {
  const [jobs, setJobs] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/jobs")
      .then((res) => res.json())
      .then((data) => setJobs(data))
      .catch((err) => console.error("Error fetching jobs:", err));
  }, []);

  return (
    <div className="jobs-container">
      <h2>Available Jobs</h2>
      <div className="jobs-grid">
        {jobs.map((job) => (
          <div className="job-card" key={job.id}>
            <h3>{job.title}</h3>
            <p><strong>Company:</strong> {job.company}</p>
            <p><strong>Location:</strong> {job.location}</p>
            {/* <p>{job.description}</p> */}
            <p><strong>Salary:</strong> ₹{job.salary.toLocaleString()}</p>
              {/* Render skills as badges */}
            <div className="skills-container">
              {job.skillsList?.map((skill, index) => (
                <span className="skill-badge" key={index}>
                  {skill}
                </span>
              ))}
            </div>

            
            <button className="apply-btn">Apply Now</button>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Jobs;
