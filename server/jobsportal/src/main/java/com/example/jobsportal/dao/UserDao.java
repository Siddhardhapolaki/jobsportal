package com.example.jobsportal.dao;

import com.example.jobsportal.model.User;
import com.example.jobsportal.util.DBConnection;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class UserDao {

    private final Connection conn;

    public UserDao() throws SQLException {
        this.conn = DBConnection.getConnection();
    }

    // Find user by email
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();
        User user = null;
        if (rs.next()) {
            user = new User();
            user.setId(rs.getLong("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
        }
       System.out.println("user"+user);
        rs.close();
        ps.close();
        return user;
    }

    // Save new user
    public User save(User user) throws SQLException {
        String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, user.getName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());

        int affectedRows = ps.executeUpdate();

        if (affectedRows == 0) {
            throw new SQLException("Creating user failed, no rows affected.");
        }

        ResultSet generatedKeys = ps.getGeneratedKeys();
        if (generatedKeys.next()) {
            user.setId(generatedKeys.getLong(1));
        }

        ps.close();
        return user;
    }
}


