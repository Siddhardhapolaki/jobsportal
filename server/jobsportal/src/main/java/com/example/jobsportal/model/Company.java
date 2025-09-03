package com.example.jobsportal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "companies")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String logoUrl;
    private String location;
    private String industry;
    private String description;
    private String websiteUrl;
    private Integer employeesCount;
    private Integer jobsCount;
    private Integer foundedYear;

    public Company() {}

    public Company(String name, String logoUrl, String location, String industry, String description,
                   String websiteUrl, Integer employeesCount, Integer jobsCount, Integer foundedYear) {
        this.name = name;
        this.logoUrl = logoUrl;
        this.location = location;
        this.industry = industry;
        this.description = description;
        this.websiteUrl = websiteUrl;
        this.employeesCount = employeesCount;
        this.jobsCount = jobsCount;
        this.foundedYear = foundedYear;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getWebsiteUrl() { return websiteUrl; }
    public void setWebsiteUrl(String websiteUrl) { this.websiteUrl = websiteUrl; }

    public Integer getEmployeesCount() { return employeesCount; }
    public void setEmployeesCount(Integer employeesCount) { this.employeesCount = employeesCount; }

    public Integer getJobsCount() { return jobsCount; }
    public void setJobsCount(Integer jobsCount) { this.jobsCount = jobsCount; }

    public Integer getFoundedYear() { return foundedYear; }
    public void setFoundedYear(Integer foundedYear) { this.foundedYear = foundedYear; }
}
