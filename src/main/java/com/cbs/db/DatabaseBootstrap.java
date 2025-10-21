package com.cbs.db;

import com.cbs.util.SqlRunner;

public final class DatabaseBootstrap {
    private DatabaseBootstrap() {}

    public static void initialize() {
        SqlRunner.runClasspathSql("schema.sql");
    }
}
