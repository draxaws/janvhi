package com.cbs.util;

import com.cbs.db.ConnectionManager;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;

public final class SqlRunner {
    private SqlRunner() {}

    public static void runClasspathSql(String resource) {
        try (InputStream in = SqlRunner.class.getClassLoader().getResourceAsStream(resource)) {
            if (in == null) return;
            String sql = new BufferedReader(new InputStreamReader(in))
                    .lines()
                    .collect(Collectors.joining("\n"));
            executeSql(sql);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read SQL resource: " + resource, e);
        }
    }

    private static void executeSql(String sql) {
        try (Connection conn = ConnectionManager.getConnection(); Statement st = conn.createStatement()) {
            for (String stmt : sql.split(";")) {
                String trimmed = stmt.trim();
                if (!trimmed.isEmpty()) {
                    st.execute(trimmed);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute SQL", e);
        }
    }
}
