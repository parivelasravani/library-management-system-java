import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "Sravani@123";

            con = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected successfully");

        } catch (Exception e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }

        return con;
    }
}