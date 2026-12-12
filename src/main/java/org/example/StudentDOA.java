package org.example;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    private final DataSource dataSource;

    public StudentDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // CREATE - Add student
    public int addStudent(Student student) throws SQLException {

        String sql =
                "INSERT INTO students (name, age, course) VALUES (?, ?, ?)";

        try (
                Connection con = dataSource.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getCourse());

            return ps.executeUpdate();
        }
    }

    // READ - Display all students
    public List<Student> getAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT name, age, course FROM students";

        try (
                Connection con = dataSource.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Student student = new Student(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course")
                );

                students.add(student);
            }
        }

        return students;
    }

    // READ - Search by name
    public List<Student> searchStudent(String name)
            throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql =
                "SELECT name, age, course FROM students WHERE name = ?";

        try (
                Connection con = dataSource.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Student student = new Student(
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("course")
                    );

                    students.add(student);
                }
            }
        }

        return students;
    }

    // UPDATE - Update student details
    public int updateStudent(
            String oldName,
            String newName,
            int age,
            String course
    ) throws SQLException {

        String sql =
                "UPDATE students SET name = ?, age = ?, course = ? WHERE name = ?";

        try (
                Connection con = dataSource.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, newName);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setString(4, oldName);

            return ps.executeUpdate();
        }
    }

    // DELETE - Delete student
    public int deleteStudent(String name) throws SQLException {

        String sql = "DELETE FROM students WHERE name = ?";

        try (
                Connection con = dataSource.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);

            return ps.executeUpdate();
        }
    }

    // TRANSACTION - Insert multiple students atomically
    public int addStudentsTransaction(List<Student> students)
            throws SQLException {

        String sql =
                "INSERT INTO students (name, age, course) VALUES (?, ?, ?)";

        try (Connection con = dataSource.getConnection()) {

            con.setAutoCommit(false);

            try (
                    PreparedStatement ps = con.prepareStatement(sql)
            ) {

                for (Student student : students) {

                    ps.setString(1, student.getName());
                    ps.setInt(2, student.getAge());
                    ps.setString(3, student.getCourse());

                    ps.addBatch();
                }

                int[] results = ps.executeBatch();

                for (int result : results) {
                    if (result == Statement.EXECUTE_FAILED) {
                        throw new SQLException(
                                "A student insert failed"
                        );
                    }
                }

                con.commit();

                return results.length;

            } catch (SQLException e) {

                try {
                    con.rollback();
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }

                throw e;
            }
        }
    }
}