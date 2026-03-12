import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");

            System.out.println("1 Add Book");
            System.out.println("2 View Books");
            System.out.println("3 Add Student");
            System.out.println("4 Issue Book");
            System.out.println("5 Exit");

            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    BookOperations.addBook();
                    break;

                case 2:
                    BookOperations.viewBooks();
                    break;

                case 3:
                    StudentOperations.addStudent();
                    break;

                case 4:
                    StudentOperations.issueBook();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}