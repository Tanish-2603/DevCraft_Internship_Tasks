import java.io.*;
import java.util.*;

class Book {
    private String title;
    private String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    String getTitle() {
        return title;
    }

    String getAuthor() {
        return author;
    }
}

public class BookCatalog {
    static ArrayList<Book> books = new ArrayList<>();
    static final String FILE_NAME = "books.txt";

    static void addBook(Scanner sc) {
        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter author: ");
        String author = sc.nextLine();

        books.add(new Book(title, author));
        saveBooks();

        System.out.println("Book added successfully.");
    }

    static void searchBook(Scanner sc) {
        System.out.print("Enter title to search: ");
        String title = sc.nextLine();

        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Book Found!");
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    static void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n--- Book Catalog ---");

        for (Book book : books) {
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("-------------------");
        }
    }

    static void saveBooks() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);

            for (Book book : books) {
                writer.write(book.getTitle() + "|" + book.getAuthor() + "\n");
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }

    static void loadBooks() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split("\\|");

                if (data.length == 2) {
                    books.add(new Book(data[0], data[1]));
                }
            }

            fileScanner.close();

        } catch (IOException e) {
            System.out.println("Error loading books.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        loadBooks();

        while (true) {
            System.out.println("\n--- Book Catalog ---");
            System.out.println("1. Add Book");
            System.out.println("2. Search by Title");
            System.out.println("3. List All Books");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addBook(sc);
                    break;

                case 2:
                    searchBook(sc);
                    break;

                case 3:
                    listBooks();
                    break;

                case 4:
                    saveBooks();
                    System.out.println("Catalog saved. Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}