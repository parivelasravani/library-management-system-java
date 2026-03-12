
import java.sql.*;
import java.util.Scanner;

public class StudentOperations {

    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            String query = "insert into students(name) values(?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);

            ps.executeUpdate();

            System.out.println("Student Added");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void issueBook() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int sid = sc.nextInt();

            System.out.print("Enter Book ID: ");
            int bid = sc.nextInt();

            String query = "insert into issue_book(student_id,book_id,issue_date) values(?,?,curdate())";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, sid);
            ps.setInt(2, bid);

            ps.executeUpdate();

            System.out.println("Book Issued");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}