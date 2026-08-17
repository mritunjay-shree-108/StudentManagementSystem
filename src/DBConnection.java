import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection connection = null;

        try {
            String url = "jdbc:mysql://localhost:3306/student_db";
            String username = "root";
            String password = System.getenv("MYSQL_PASSWORD");

            connection = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully!");

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            System.out.println(e);
        }

        return connection;
    }
}