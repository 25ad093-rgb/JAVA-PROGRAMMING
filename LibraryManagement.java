import java.util.Scanner;
abstract class Person {
    String name;
    int id;
    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }
    abstract void display();
}
class Student extends Person {
    Student(String name, int id) {
        super(name, id);
    }
    @Override
    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + id);
    }
}
class Book {
    private int bookId;
    private String bookName;
    private String author;
    private boolean issued = false;
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
    }
    public int getBookId() {
        return bookId;
    }
    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Status: " +
            (issued ? "Issued" : "Available"));
    }
    public void issueBook() {
        if (issued == false) {
            issued = true;
            System.out.println("Book Issued Successfully!");
        } else {
            System.out.println("Book Already Issued!");
        }
    }
    public void returnBook() {
        if (issued == true) {
            issued = false;
            System.out.println("Book Returned Successfully!");
        } else {
            System.out.println("Book Not Issued!");
        }
    }
}
class Library {
    Book book;
    void addBook(Book book) {
        this.book = book;
        System.out.println("Book Added Successfully!");
    }
    void displayBook() {
        if (book != null) {
            book.displayBook();
        } else {
            System.out.println("No Book Found!");
        }
    }
    void issueBook(int id) {
        if (book != null && book.getBookId() == id) {
            book.issueBook();
        } else {
            System.out.println("Book Not Found!");
        }
    }
    void returnBook(int id) {
        if (book != null && book.getBookId() == id) {
            book.returnBook();
        } else {
            System.out.println("Book Not Found!");
        }
    }
}
public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;
        do {
            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Book");
            System.out.println("3. Register Student");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    Book b = new Book(id, name, author);
                    library.addBook(b);
                    break;
                case 2:
                    library.displayBook();
                    break;
                case 3:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();
                    Student s = new Student(sname, sid);
                    s.display();
                    break;
                case 4:
                    System.out.print("Enter Book ID: ");
                    int issueId = sc.nextInt();
                    library.issueBook(issueId);
                    break;
                case 5:
                    System.out.print("Enter Book ID: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;
                case 6:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 6);
        sc.close();
    }
}
