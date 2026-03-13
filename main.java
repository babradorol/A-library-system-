import java.util.Scanner;

22333public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Member ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Member Name: ");
            String name = sc.nextLine();

            Member member = new Member(id, name, "email@mail.com", "070000000");


            System.out.print("Book ID: ");
            int bookId = sc.nextInt();
            sc.nextLine();

            System.out.print("Book Title: ");
            String title = sc.nextLine();

            Book book = new Book(bookId, title, "Author", true);


            member.displayInfo();
            book.viewDetails();

            member.borrowItem();
            book.borrowItem();

        }

        catch (Exception e) {
            System.out.println("Invalid input.");
        }

        finally {
            System.out.println("See you next time");
        }

        sc.close();
    }
}