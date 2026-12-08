import java.sql.*;
import java.util.Scanner;

public class DeleteStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_management";
        String user = "root";
        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isEmpty()) {
            System.out.println("Please set DB_PASSWORD first.");
            return;
        }

        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();

            System.out.print("Are you sure you want to delete? (yes/no): ");
            String confirm = sc.next();

            if (!confirm.equalsIgnoreCase("yes")) {
                System.out.println("Deletion cancelled.");
                return;
            }

            String sql = "DELETE FROM students WHERE id = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student deleted successfully!");
                } else {
                    System.out.println("Student ID not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
