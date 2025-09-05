package com.example.jobsportal.dao;

import com.example.jobsportal.model.Company;
import com.example.jobsportal.util.DBConnection;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CompanyDao {

    private final Connection conn;

    public CompanyDao() throws SQLException {
        this.conn = DBConnection.getConnection();
    }

    // Get all companies
    public List<Company> findAll() throws SQLException {
        List<Company> companies = new ArrayList<>();
        String sql = "SELECT * FROM companies";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            Company company = new Company();
            company.setId(rs.getLong("id"));
            company.setName(rs.getString("name"));
            company.setLogoUrl(rs.getString("logo_url"));
            company.setLocation(rs.getString("location"));
            company.setIndustry(rs.getString("industry"));
            company.setDescription(rs.getString("description"));
            company.setWebsiteUrl(rs.getString("website_url"));
            company.setEmployeesCount(rs.getInt("employees_count"));
            company.setJobsCount(rs.getInt("jobs_count"));
            company.setFoundedYear(rs.getInt("founded_year"));
            companies.add(company);
        }

        rs.close();
        stmt.close();
        return companies;
    }

    // Save company
    public boolean save(Company company) throws SQLException {
        String sql = "INSERT INTO companies (name, logoUrl, location, industry, description, websiteUrl, employeesCount, jobsCount, foundedYear) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, company.getName());
        ps.setString(2, company.getLogoUrl());
        ps.setString(3, company.getLocation());
        ps.setString(4, company.getIndustry());
        ps.setString(5, company.getDescription());
        ps.setString(6, company.getWebsiteUrl());
        ps.setInt(7, company.getEmployeesCount());
        ps.setInt(8, company.getJobsCount());
        ps.setInt(9, company.getFoundedYear());

        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }

    // Delete company
    public boolean deleteById(Long id) throws SQLException {
        String sql = "DELETE FROM companies WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setLong(1, id);

        int rows = ps.executeUpdate();
        ps.close();
        return rows > 0;
    }
}

