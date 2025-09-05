package com.example.jobsportal.model;

import java.sql.Timestamp;

public class AppliedJob {

    private int id;
    private int userId;
    private int jobId;
    private String jobTitle;      // Optional: to store job title when joining with jobs table
    private String companyName;   // Optional: to store company name when joining with jobs table
    private Timestamp appliedDate;

    // Default constructor
    public AppliedJob() {}

    // Parameterized constructor (optional)
    public AppliedJob(int id, int userId, int jobId, String jobTitle, String companyName, Timestamp appliedDate) {
        this.id = id;
        this.userId = userId;
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.appliedDate = appliedDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Timestamp getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(Timestamp appliedDate) {
        this.appliedDate = appliedDate;
    }
}
