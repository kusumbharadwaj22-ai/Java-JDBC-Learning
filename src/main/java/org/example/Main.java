package org.example;
import java.io.FileInputStream;
import java.sql.*;
import java.util.Properties;


public class Main {

    public static void main(String[] args) throws Exception {
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream("db.properties")) {
            p.load(in);
        }
        try (Connection c = DriverManager.getConnection(
                p.getProperty("db.url"),
                p.getProperty("db.user"),
                p.getProperty("db.password"))) {
            System.out.println("Connected: " + !c.isClosed());
        }
    }
}