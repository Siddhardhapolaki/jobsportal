package com.example.jobsportal.util;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Component
public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/jobsportal";
    private static final String USER = "root";
    private static final String PASSWORD = "Siddhardha@12345";

    private static Connection connection = null;

    // @Value("${spring.datasource.url}")
    // private String urlProp;

    // @Value("${spring.datasource.username}")
    // private String usernameProp;

    // @Value("${spring.datasource.password}")
    // private String passwordProp;

    // @PostConstruct
    // private void init() {
    //     // Initialize static fields after Spring injects values
    //     url = urlProp;
    //     username = usernameProp;
    //     password = passwordProp;
    // }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL,USER,PASSWORD);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                throw new SQLException("MySQL Driver not found");
            }
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

