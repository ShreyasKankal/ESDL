import java.util.Scanner;

// Student class
class Student {
    String name;
    int rollNo;
    float marks;

    // Method to input student data
    void inputData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();

        System.out.print("Enter Marks: ");
        marks = sc.nextFloat();
    }

    // Method to display student result
    void displayResult() {
        System.out.println("\n--- Student Result ---");
        System.out.println("Name   : " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks  : " + marks);
    }
}

// Book class with constructor overloading
class Book {
    String title;
    String author;
    double price;

    // Constructor 1: Title only
    Book(String title) {
        this.title = title;
        this.author = "Unknown";
        this.price = 0.0;
    }

    // Constructor 2: Title and Author
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 0.0;
    }

    // Constructor 3: Title, Author, and Price
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book details
    void displayBook() {
        System.out.println("\n--- Book Details ---");
        System.out.println("Title : " + title);
        System.out.println("Author: " + author);
        System.out.println("Price : " + price);
    }
}

// Main class
public class assignment6 {
    public static void main(String[] args) {
        // Test Student class
        Student s1 = new Student();
        s1.inputData();
        s1.displayResult();

        // Test Book class with constructor overloading
        Book b1 = new Book("Java Programming");
        Book b2 = new Book("Python Basics", "Alice Smith");
        Book b3 = new Book("Data Structures", "Bob Johnson", 499.99);

        b1.displayBook();
        b2.displayBook();
        b3.displayBook();
    }
}
