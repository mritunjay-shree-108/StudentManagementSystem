import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    // Add Student
    public static void addStudent() {

        sc.nextLine();

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter student age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter student grade: ");
        String grade = sc.nextLine();

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "INSERT INTO students (name, age, grade) VALUES (?, ?, ?)";

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, name);
            statement.setInt(2, age);
            statement.setString(3, grade);

            statement.executeUpdate();

            System.out.println("Student added successfully!");

        } catch (Exception e) {

            System.out.println("Something went wrong!");
            System.out.println(e);
        }
    }

    // View All Students
    public static void viewStudents() {

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM students";

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet result = statement.executeQuery();

            System.out.println("\n========== ALL STUDENTS ==========");

            while (result.next()) {

                System.out.println(
                    "ID: " + result.getInt("id") +
                    ", Name: " + result.getString("name") +
                    ", Age: " + result.getInt("age") +
                    ", Grade: " + result.getString("grade")
                );
            }

        } catch (Exception e) {

            System.out.println("Something went wrong!");
            System.out.println(e);
        }
    }

    // Search Student
    public static void searchStudent() {

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "SELECT * FROM students WHERE id = ?";

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, id);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                System.out.println("\n========== STUDENT FOUND ==========");
                System.out.println("ID: " + result.getInt("id"));
                System.out.println("Name: " + result.getString("name"));
                System.out.println("Age: " + result.getInt("age"));
                System.out.println("Grade: " + result.getString("grade"));

            } else {

                System.out.println("Student not found!");
            }

        } catch (Exception e) {

            System.out.println("Something went wrong!");
            System.out.println(e);
        }
    }

    // Update Student
    public static void updateStudent() {

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter new grade: ");
        String grade = sc.nextLine();

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "UPDATE students SET name = ?, age = ?, grade = ? WHERE id = ?";

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, name);
            statement.setInt(2, age);
            statement.setString(3, grade);
            statement.setInt(4, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {

                System.out.println("Student updated successfully!");

            } else {

                System.out.println("Student not found!");
            }

        } catch (Exception e) {

            System.out.println("Something went wrong!");
            System.out.println(e);
        }
    }

    // Delete Student
    public static void deleteStudent() {

        System.out.print("Enter student ID to delete: ");
        int id = sc.nextInt();

        try {

            Connection connection = DBConnection.getConnection();

            String sql = "DELETE FROM students WHERE id = ?";

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {

                System.out.println("Student deleted successfully!");

            } else {

                System.out.println("Student not found!");
            }

        } catch (Exception e) {

            System.out.println("Something went wrong!");
            System.out.println(e);
        }
    }
}