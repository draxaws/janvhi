package com.cbs.db;

import com.cbs.config.AppConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionManager {
    private static final String URL = AppConfig.get("cbs.db.url", "jdbc:mysql://localhost:3306/cbs");
    private static final String USER = AppConfig.get("cbs.db.user", "root");
    private static final String PASSWORD = AppConfig.get("cbs.db.password", "");

    private ConnectionManager() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
