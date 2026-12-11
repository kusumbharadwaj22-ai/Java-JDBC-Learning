
package org.example;

import java.util.Scanner;
import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_practice";
        String uname = "root";
        String pswrd = "Kay@22";

        String sql1 = "SELECT * FROM students";
        String sql2 = "SELECT * FROM students WHERE name=?";

        try (
                Connection con = DriverManager.getConnection(url, uname, pswrd);
                Statement s = con.createStatement();
                ResultSet rs = s.executeQuery(sql1);
                PreparedStatement ps = con.prepareStatement(sql2);
                Scanner sc = new Scanner(System.in)
        ) {

            // 1. Display all students
            System.out.println("========== ALL STUDENTS ==========");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("course")
                );
            }

            // 2. Search student by name
            System.out.println("\nEnter the user's name:");
            String name = sc.nextLine();

            ps.setString(1, name);

            boolean found = false;

            try (ResultSet rs2 = ps.executeQuery()) {

                while (rs2.next()) {
                    System.out.println(
                            rs2.getInt("id") + " | " +
                                    rs2.getString("name") + " | " +
                                    rs2.getInt("age") + " | " +
                                    rs2.getString("course")
                    );

                    found = true;
                }

            }

            if (!found) {
                System.out.println("No student found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
