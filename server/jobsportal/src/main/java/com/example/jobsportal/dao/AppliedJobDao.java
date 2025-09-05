package com.example.jobsportal.dao;

import com.example.jobsportal.model.AppliedJob;
import com.example.jobsportal.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppliedJobDao {

    private Connection conn;

    public AppliedJobDao() throws SQLException {
        this.conn = DBConnection.getConnection();
    }

    // Apply for a job
    public boolean applyJob(int userId, int jobId) throws SQLException {
        String sql = "INSERT INTO applied_jobs (user_id, job_id) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            return ps.executeUpdate() > 0;
        }
    }

    // Get all applied jobs of a user
    public List<AppliedJob> getAppliedJobsByUser(int userId) throws SQLException {
        String sql = "SELECT aj.id, j.id as job_id, j.title, j.company, aj.applied_date " +
                     "FROM applied_jobs aj " +
                     "JOIN jobs j ON aj.job_id = j.id " +
                     "WHERE aj.user_id = ?";
        List<AppliedJob> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                AppliedJob aj = new AppliedJob();
                aj.setId(rs.getInt("id"));
                aj.setJobId(rs.getInt("job_id"));
                aj.setJobTitle(rs.getString("title"));
                aj.setCompanyName(rs.getString("company"));
                aj.setAppliedDate(rs.getTimestamp("applied_date"));
                list.add(aj);
            }
        }
        return list;
    }
}
