package com.example.jobsportal.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.*;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String company;
    private String location;
    private String description;
    private double salary;
    private String skills;


    public Job() {}

    public Job(String title, String company, String location, String description, double salary, List<String> skills) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.description = description;
        this.salary = salary;
        setSkillsList(skills);
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getSalary() {
        System.out.println("in salary getter fun:"); return salary; }
    public void setSalary(double salary) { this.salary = salary; }

     public List<String> getSkillsList() {
        if (skills == null || skills.isEmpty()) {
            return List.of();
        }
        return Arrays.stream(skills.split(","))
                     .map(String::trim)
                     .collect(Collectors.toList());
    }

    public void setSkillsList(List<String> skillsList) {
        this.skills = String.join(",", skillsList);
    }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    
}
