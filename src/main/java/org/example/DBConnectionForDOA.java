package org.example;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DBConnection {

    private static HikariDataSource dataSource;

    public static HikariDataSource getDataSource() {

        if (dataSource == null) {

            HikariConfig config = new HikariConfig();

            config.setJdbcUrl(
                    System.getenv().getOrDefault(
                            "DB_URL",
                            "jdbc:mysql://localhost:3306/jdbc_practice"
                    )
            );

            config.setUsername(
                    System.getenv().getOrDefault("DB_USER", "root")
            );

            String password = System.getenv("DB_PASSWORD");

            if (password == null || password.isBlank()) {
                throw new IllegalStateException(
                        "Please configure DB_PASSWORD"
                );
            }

            config.setPassword(password);

            config.setMaximumPoolSize(5);
            config.setMinimumIdle(1);

            dataSource = new HikariDataSource(config);
        }

        return dataSource;
    }

    public static void closeDataSource() {

        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}