import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "Sravani@123";

            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("SUCCESS: Database connected");
            con.close();
        } catch (Exception e) {
            System.out.println("FAILED:");
            e.printStackTrace();
        }
    }
}