package com.example.jobsportal.dao;

import com.example.jobsportal.model.Job;
import com.example.jobsportal.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDao {

    private Connection conn;

    public JobDao() throws SQLException {
        this.conn = DBConnection.getConnection();
    }

    // Get all jobs
    public List<Job> findAll() throws SQLException {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Job job = new Job();
            job.setId(rs.getLong("id"));
            job.setTitle(rs.getString("title"));
            job.setCompany(rs.getString("company"));
            job.setLocation(rs.getString("location"));
            job.setDescription(rs.getString("description"));
            job.setSalary(rs.getDouble("salary"));
            job.setSkills(rs.getString("skills"));
            jobs.add(job);
        }

        rs.close();
        stmt.close();
        return jobs;
    }

    // Save a job
    public boolean save(Job job) throws SQLException {
        String sql = "INSERT INTO jobs (title, company, location, description, salary, skills) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, job.getTitle());
        ps.setString(2, job.getCompany());
        ps.setString(3, job.getLocation());
        ps.setString(4, job.getDescription());
        ps.setDouble(5, job.getSalary());
        ps.setString(6, job.getSkills());

        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    // Delete job
    public boolean deleteById(Long id) throws SQLException {
        String sql = "DELETE FROM jobs WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setLong(1, id);

        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }
}
