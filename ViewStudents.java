import java.sql.*;

public class ViewStudents {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_management";
        String user = "root";
        String password = System.getenv("DB_PASSWORD");

        String sql = "SELECT * FROM students";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("===== STUDENT RECORDS =====");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("-------------------------");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}