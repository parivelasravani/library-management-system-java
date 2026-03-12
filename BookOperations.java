import java.sql.*;
import java.util.Scanner;

public class BookOperations {

    static Scanner sc = new Scanner(System.in);

    public static void addBook() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            String query = "insert into books(title,author) values(?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, title);
            ps.setString(2, author);

            ps.executeUpdate();

            System.out.println("Book Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from books";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("book_id") + " | "
                        + rs.getString("title") + " | "
                        + rs.getString("author"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}