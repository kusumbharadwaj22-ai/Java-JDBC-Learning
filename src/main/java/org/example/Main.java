package org.example;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            StudentDAO dao = new StudentDAO(
                    DBConnection.getDataSource()
            );

            boolean running = true;

            while (running) {

                System.out.println("\n========== STUDENT MANAGEMENT ==========");
                System.out.println("1. Add Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Transaction Demo");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");

                int choice;

                try {
                    choice = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid number.");
                    continue;
                }

                try {

                    switch (choice) {

                        case 1: {

                            System.out.print("Enter name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter age: ");
                            int age = Integer.parseInt(sc.nextLine());

                            System.out.print("Enter course: ");
                            String course = sc.nextLine();

                            Student student =
                                    new Student(name, age, course);

                            int rows = dao.addStudent(student);

                            System.out.println(
                                    rows > 0
                                            ? "Student added successfully."
                                            : "Student was not added."
                            );

                            break;
                        }

                        case 2: {

                            List<Student> students =
                                    dao.getAllStudents();

                            if (students.isEmpty()) {
                                System.out.println("No students found.");
                            } else {
                                for (Student student : students) {
                                    System.out.println(student);
                                }
                            }

                            break;
                        }

                        case 3: {

                            System.out.print("Enter student name: ");
                            String name = sc.nextLine();

                            List<Student> students =
                                    dao.searchStudent(name);

                            if (students.isEmpty()) {
                                System.out.println("Student not found.");
                            } else {
                                for (Student student : students) {
                                    System.out.println(student);
                                }
                            }

                            break;
                        }

                        case 4: {

                            System.out.print(
                                    "Enter the current student name: "
                            );
                            String oldName = sc.nextLine();

                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();

                            System.out.print("Enter new age: ");
                            int age = Integer.parseInt(sc.nextLine());

                            System.out.print("Enter new course: ");
                            String course = sc.nextLine();

                            int rows = dao.updateStudent(
                                    oldName,
                                    newName,
                                    age,
                                    course
                            );

                            System.out.println(
                                    rows + " record(s) updated."
                            );

                            break;
                        }

                        case 5: {

                            System.out.print(
                                    "Enter student name to delete: "
                            );

                            String name = sc.nextLine();

                            int rows = dao.deleteStudent(name);

                            System.out.println(
                                    rows + " record(s) deleted."
                            );

                            break;
                        }

                        case 6: {

                            List<Student> students =
                                    new ArrayList<>();

                            for (int i = 1; i <= 2; i++) {

                                System.out.println(
                                        "\nEnter details of student " + i
                                );

                                System.out.print("Name: ");
                                String name = sc.nextLine();

                                System.out.print("Age: ");
                                int age = Integer.parseInt(sc.nextLine());

                                System.out.print("Course: ");
                                String course = sc.nextLine();

                                students.add(
                                        new Student(name, age, course)
                                );
                            }

                            int rows =
                                    dao.addStudentsTransaction(students);

                            System.out.println(
                                    rows + " students added successfully. " +
                                            "Transaction committed."
                            );

                            break;
                        }

                        case 7:

                            running = false;
                            System.out.println("Exiting application.");
                            break;

                        default:

                            System.out.println("Invalid choice.");
                    }

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Invalid number. Please try again."
                    );

                } catch (SQLException e) {

                    System.out.println(
                            "Database operation failed: " + e.getMessage()
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Database connection failed: " + e.getMessage()
            );

        } catch (RuntimeException e) {

            System.out.println(
                    "Application configuration error: " + e.getMessage()
            );

        } finally {

            DBConnection.closeDataSource();
        }
    }
}