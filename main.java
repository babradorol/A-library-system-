import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        try {
            
            File file = new File("books.txt");

            if (file.exists()) {
                Scanner fileReader = new Scanner(file);

                while (fileReader.hasNextLine()) {
                    String line = fileReader.nextLine();
                    String[] data = line.split(",");

                    Book b = new Book(1, data[0], data[1], true);
                    books.add(b);
                }

                fileReader.close();
                System.out.println("Existing books loaded.");
            } else {
                System.out.println("No file found. A new one will be created.");
            }

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }

        try {
            
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            Book book = new Book(id, title, author, true);
            books.add(book);

            // Display
            System.out.println("\nBooks in Library:");
            for (Book b : books) {
                b.viewDetails();
            }

            
            FileWriter writer = new FileWriter("books.txt");

            for (Book b : books) {
                writer.write(b.getTitle() + "," + b.getAuthor() + "\n");
            }

            writer.close();

            
            System.out.println("Saved " + books.size() + " book(s) to books.txt");

            
            System.out.println("\n--- File Content ---");
            Scanner check = new Scanner(new File("books.txt"));

            while (check.hasNextLine()) {
                System.out.println(check.nextLine());
            }

            check.close();

        } catch (Exception e) {
            System.out.println("Something went wrong.");
        }

        sc.close();
        System.out.println("Program ended.");
    }
}