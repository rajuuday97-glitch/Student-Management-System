import java.sql.*;
import java.util.Scanner;

public class AddStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_management";
        String user = "root";
        String password = System.getenv("DB_PASSWORD");

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(url, user, password)) {

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            System.out.print("Enter course: ");
            String course = sc.nextLine();

            String sql = "INSERT INTO students (name, age, email, course) VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, email);
                ps.setString(4, course);

                ps.executeUpdate();

                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}