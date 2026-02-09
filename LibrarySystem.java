import java.util.Scanner;

class Book {
    int bookId;
    String title;
    String author;
    int yearPublished;
    boolean isBorrowed;

    Book(int bookId, String title, String author, int yearPublished) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.isBorrowed = false;
    }

    void display() {
        System.out.println("Book ID: " + bookId +
                ", Title: " + title +
                ", Author: " + author +
                ", Year: " + yearPublished +
                ", Borrowed: " + (isBorrowed ? "Yes" : "No"));
    }
}

class Student {
    int studentNumber;
    String name;
    int yearOfStudy;
    int borrowedCount;
    int[] borrowedBookIds = new int[3];

    Student(int studentNumber, String name, int yearOfStudy) {
        this.studentNumber = studentNumber;
        this.name = name;
        this.yearOfStudy = yearOfStudy;
        this.borrowedCount = 0;
    }

    boolean borrowBook(int bookId) {
        if (borrowedCount >= 3) {
            return false;
        }
        borrowedBookIds[borrowedCount++] = bookId;
        return true;
    }

    void display() {
        System.out.println("Student Number: " + studentNumber +
                ", Name: " + name +
                ", Year of Study: " + yearOfStudy +
                ", Books Borrowed: " + borrowedCount);
    }
}

public class LibrarySystem {
    static Book[] books = new Book[50];
    static Student[] students = new Student[50];
    static int bookCount = 0;
    static int studentCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add Student");
            System.out.println("3. Search Book");
            System.out.println("4. Search Student");
            System.out.println("5. Borrow Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addBook(sc);
                case 2 -> addStudent(sc);
                case 3 -> searchBook(sc);
                case 4 -> searchStudent(sc);
                case 5 -> borrowBook(sc);
                case 6 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }

    static void addBook(Scanner sc) {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < bookCount; i++) {
            if (books[i].bookId == id) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();
        System.out.print("Enter Year Published: ");
        int year = sc.nextInt();

        books[bookCount++] = new Book(id, title, author, year);
        System.out.println("Book added successfully.");
    }

    static void addStudent(Scanner sc) {
        System.out.print("Enter Student Number: ");
        int num = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < studentCount; i++) {
            if (students[i].studentNumber == num) {
                System.out.println("Student number already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Year of Study: ");
        int year = sc.nextInt();

        students[studentCount++] = new Student(num, name, year);
        System.out.println("Student added successfully.");
    }

    static void searchBook(Scanner sc) {
        System.out.print("Search by (1) ID or (2) Title: ");
        int option = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        if (option == 1) {
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            for (int i = 0; i < bookCount; i++) {
                if (books[i].bookId == id) {
                    books[i].display();
                    found = true;
                }
            }
        } else {
            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();
            for (int i = 0; i < bookCount; i++) {
                if (books[i].title.equalsIgnoreCase(title)) {
                    books[i].display();
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    static void searchStudent(Scanner sc) {
        System.out.print("Search by (1) Number or (2) Name: ");
        int option = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        if (option == 1) {
            System.out.print("Enter Student Number: ");
            int num = sc.nextInt();
            for (int i = 0; i < studentCount; i++) {
                if (students[i].studentNumber == num) {
                    students[i].display();
                    found = true;
                }
            }
        } else {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            for (int i = 0; i < studentCount; i++) {
                if (students[i].name.equalsIgnoreCase(name)) {
                    students[i].display();
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    static void borrowBook(Scanner sc) {
        System.out.print("Enter Student Number: ");
        int studentNum = sc.nextInt();
        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();

        Student student = null;
        Book book = null;

        for (int i = 0; i < studentCount; i++) {
            if (students[i].studentNumber == studentNum) {
                student = students[i];
                break;
            }
        }

        for (int i = 0; i < bookCount; i++) {
            if (books[i].bookId == bookId) {
                book = books[i];
                break;
            }
        }

        if (student == null || book == null) {
            System.out.println("Student or Book not found.");
            return;
        }

        if (book.isBorrowed) {
            System.out.println("Book is already borrowed.");
            return;
        }

        if (student.borrowBook(bookId)) {
            book.isBorrowed = true;
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Student has already borrowed 3 books.");
        }
    }
}
