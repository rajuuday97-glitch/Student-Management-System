import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_management";
        String user = "root";
        String password = System.getenv("DB_PASSWORD");

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            System.out.println("Database connected successfully!");

        } catch (SQLException e) {

            System.out.println("Connection failed!");
            System.out.println(e.getMessage());
        }
    }
}