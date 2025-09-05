import React, { useState } from "react";

const JobPost = () => {
  const [title, setTitle] = useState("");
  const [company, setCompany] = useState("");
  const [location, setLocation] = useState("");
  const [description, setDescription] = useState("");
  const [salary, setSalary] = useState("");
  const [skills, setSkills] = useState([]);   // multiple skills
  const [skillInput, setSkillInput] = useState("");

  const userId = localStorage.getItem("userId"); // company id

  // Add skill on Enter
  const handleSkillKeyDown = (e) => {
    if (e.key === "Enter" && skillInput.trim() !== "") {
      e.preventDefault();
      if (!skills.includes(skillInput.trim())) {
        setSkills([...skills, skillInput.trim()]);
      }
      setSkillInput("");
    }
  };

  // Remove a skill
  const removeSkill = (skillToRemove) => {
    setSkills(skills.filter((s) => s !== skillToRemove));
  };

  // Submit job post
  const handleSubmit = async (e) => {
    e.preventDefault();

    const jobData = {
      title,
      company,
      location,
      description,
      salary: parseFloat(salary),
      skills: skills.join(","), // backend gets skills as comma-separated string
      postedBy: userId
    };

    try {
      const response = await fetch("http://localhost:8080/api/jobs/post", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(jobData),
      });

      if (response.ok) {
        alert("Job posted successfully!");
        // Reset form
        setTitle("");
        setCompany("");
        setLocation("");
        setDescription("");
        setSalary("");
        setSkills([]);
      } else {
        alert("Failed to post job.");
      }
    } catch (err) {
      console.error(err);
      alert("Error posting job");
    }
  };

  return (
    <div className="form-container">
      <h2>Post a Job</h2>
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Job Title"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
        />
        <input
          type="text"
          placeholder="Company Name"
          value={company}
          onChange={(e) => setCompany(e.target.value)}
          required
        />
        <input
          type="text"
          placeholder="Location"
          value={location}
          onChange={(e) => setLocation(e.target.value)}
          required
        />
        <textarea
          placeholder="Job Description"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          required
        ></textarea>
        <input
          type="number"
          placeholder="Salary"
          value={salary}
          onChange={(e) => setSalary(e.target.value)}
          required
        />

        {/* Skills Input */}
        <input
          type="text"
          placeholder="Type a skill and press Enter"
          value={skillInput}
          onChange={(e) => setSkillInput(e.target.value)}
          onKeyDown={handleSkillKeyDown}
        />
        <div className="skills-container">
          {skills.map((skill, index) => (
            <span key={index} className="skill-badge">
              {skill}
              <button type="button" onClick={() => removeSkill(skill)}>×</button>
            </span>
          ))}
        </div>

        <button type="submit">Post Job</button>
      </form>
    </div>
  );
};

export default JobPost;
