import java.util.ArrayList;
import java.util.Scanner;

public class Console {

    private final Library library;
    private final Scanner scanner;

    public Console(Library library) {
        this.library = library;
        this.scanner = new Scanner(System.in);
    }

    // =========================================================
    // START PROGRAM
    // =========================================================

    public void start() {

        System.out.println("==========================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==========================================");
        System.out.println("System started successfully!");

        while (true) {

            showMenu();

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {

                System.out.println("Please enter a valid number.");

                scanner.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    removeBook();
                    break;

                case 3:
                    showAllBooks();
                    break;

                case 4:
                    searchBook();
                    break;

                case 5:
                    addStudent();
                    break;

                case 6:
                    showAllStudents();
                    break;

                case 7:
                    issueBook();
                    break;

                case 8:
                    returnBook();
                    break;

                case 9:
                    showDueBooks();
                    break;

                case 10:
                    sendDueReminders();
                    break;

                case 11:

                    System.out.println();
                    System.out.println(
                            "Thank you for using the Library Management System!"
                    );

                    scanner.close();
                    return;

                default:

                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }
        }
    }

    // =========================================================
    // MENU
    // =========================================================

    private void showMenu() {

        System.out.println();
        System.out.println("==========================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Show All Books");
        System.out.println("4. Search Book");
        System.out.println("5. Add Student");
        System.out.println("6. Show All Students");
        System.out.println("7. Issue Book");
        System.out.println("8. Return Book");
        System.out.println("9. Show Due Books");
        System.out.println("10. Due Reminders");
        System.out.println("11. Exit");

        System.out.println("==========================================");
    }

    // =========================================================
    // ADD BOOK
    // =========================================================

    private void addBook() {

        System.out.println();
        System.out.println("----------- ADD BOOK -----------");

        System.out.print("Enter book ID: ");

        int id = scanner.nextInt();
        scanner.nextLine();

        if (library.searchBook(id) != null) {

            System.out.println("Book ID already exists!");
            return;
        }

        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        if (title.trim().isEmpty() ||
                author.trim().isEmpty()) {

            System.out.println(
                    "Title and author cannot be empty!"
            );

            return;
        }

        Book book = new Book(
                id,
                title,
                author
        );

        library.addBook(book);
    }

    // =========================================================
    // REMOVE BOOK
    // =========================================================

    private void removeBook() {

        System.out.println();
        System.out.println(
                "----------- REMOVE BOOK -----------"
        );

        System.out.print("Enter book ID: ");

        int id = scanner.nextInt();

        Book book = library.searchBook(id);

        if (book == null) {

            System.out.println("Book not found!");
            return;
        }

        if (book.isIssued()) {

            System.out.println(
                    "Book is currently issued and cannot be removed!"
            );

            return;
        }

        boolean removed = library.removeBook(id);

        if (removed) {

            System.out.println(
                    "Book removed successfully!"
            );

        } else {

            System.out.println(
                    "Failed to remove book!"
            );
        }
    }

    // =========================================================
    // SHOW ALL BOOKS
    // =========================================================

    private void showAllBooks() {

        System.out.println();
        System.out.println(
                "----------- ALL BOOKS -----------"
        );

        if (library.getBooks().isEmpty()) {

            System.out.println("No books found!");
            return;
        }

        System.out.println();

        for (Book book : library.getBooks()) {

            System.out.println(book);
        }

        System.out.println();

        System.out.println(
                "Total books: "
                        + library.getBooks().size()
        );
    }

    // =========================================================
    // SEARCH BOOK
    // =========================================================

    private void searchBook() {

        System.out.println();
        System.out.println(
                "----------- SEARCH BOOK -----------"
        );

        System.out.println("1. Search by ID");
        System.out.println("2. Search by Title");

        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {

            System.out.print("Enter book ID: ");

            int id = scanner.nextInt();

            Book book = library.searchBook(id);

            if (book != null) {

                System.out.println();
                System.out.println("Book found:");
                System.out.println(book);

            } else {

                System.out.println("Book not found!");
            }

        } else if (choice == 2) {

            System.out.print("Enter book title: ");

            String title = scanner.nextLine();

            if (title.trim().isEmpty()) {

                System.out.println(
                        "Title cannot be empty!"
                );

                return;
            }

            ArrayList<Book> results =
                    library.searchByTitle(title);

            if (results.isEmpty()) {

                System.out.println(
                        "No matching books found!"
                );

                return;
            }

            System.out.println();
            System.out.println("Matching books:");

            for (Book book : results) {

                System.out.println(book);
            }

        } else {

            System.out.println("Invalid choice!");
        }
    }

    // =========================================================
    // ADD STUDENT
    // =========================================================

    private void addStudent() {

        System.out.println();
        System.out.println(
                "----------- ADD STUDENT -----------"
        );

        System.out.print("Enter student ID: ");

        int id = scanner.nextInt();
        scanner.nextLine();

        if (library.searchStudent(id) != null) {

            System.out.println(
                    "Student ID already exists!"
            );

            return;
        }

        System.out.print("Enter student name: ");

        String name = scanner.nextLine();

        if (name.trim().isEmpty()) {

            System.out.println(
                    "Student name cannot be empty!"
            );

            return;
        }

        System.out.print("Enter student email: ");

        String email = scanner.nextLine();

        if (email.trim().isEmpty()) {

            System.out.println(
                    "Student email cannot be empty!"
            );

            return;
        }

        if (!email.contains("@") ||
                !email.contains(".")) {

            System.out.println(
                    "Please enter a valid email address!"
            );

            return;
        }

        Student student = new Student(
                id,
                name,
                email
        );

        library.addStudent(student);
    }

    // =========================================================
    // SHOW ALL STUDENTS
    // =========================================================

    private void showAllStudents() {

        System.out.println();
        System.out.println(
                "----------- ALL STUDENTS -----------"
        );

        if (library.getStudents().isEmpty()) {

            System.out.println(
                    "No students found!"
            );

            return;
        }

        System.out.println();

        System.out.printf(
                "%-10s %-30s %-40s%n",
                "ID",
                "NAME",
                "EMAIL"
        );

        System.out.println(
                "--------------------------------------------------------------------------------"
        );

        for (Student student :
                library.getStudents()) {

            System.out.printf(
                    "%-10d %-30s %-40s%n",
                    student.getId(),
                    student.getName(),
                    student.getEmail()
            );
        }

        System.out.println();

        System.out.println(
                "Total students: "
                        + library.getStudents().size()
        );
    }

    // =========================================================
    // ISSUE BOOK
    // =========================================================

    private void issueBook() {

        System.out.println();
        System.out.println(
                "----------- ISSUE BOOK -----------"
        );

        System.out.print("Enter book ID: ");

        int bookId = scanner.nextInt();

        System.out.print("Enter student ID: ");

        int studentId = scanner.nextInt();

        Book book = library.searchBook(bookId);

        Student student =
                library.searchStudent(studentId);

        if (book == null) {

            System.out.println("Book not found!");
            return;
        }

        if (student == null) {

            System.out.println("Student not found!");
            return;
        }

        if (book.isIssued()) {

            System.out.println(
                    "Book is already issued!"
            );

            return;
        }

        String result =
                library.issueBook(
                        bookId,
                        studentId
                );

        if (result != null &&
                result.startsWith("SUCCESS|")) {

            String[] data =
                    result.split("\\|");

            System.out.println();

            System.out.println(
                    "=============================="
            );

            System.out.println(
                    "      BOOK ISSUE RECEIPT"
            );

            System.out.println(
                    "=============================="
            );

            System.out.println(
                    "Book ID    : " + data[1]
            );

            System.out.println(
                    "Book Title : " + data[2]
            );

            System.out.println(
                    "Student ID : " + data[3]
            );

            System.out.println(
                    "Issue Date : " + data[4]
            );

            System.out.println(
                    "Due Date   : " + data[5]
            );

            System.out.println(
                    "Status     : Issued"
            );

            System.out.println(
                    "=============================="
            );

        } else {

            System.out.println(result);
        }
    }

    // =========================================================
    // RETURN BOOK
    // =========================================================

    private void returnBook() {

        System.out.println();
        System.out.println(
                "----------- RETURN BOOK -----------"
        );

        System.out.print("Enter book ID: ");

        int bookId = scanner.nextInt();

        Book book = library.searchBook(bookId);

        if (book == null) {

            System.out.println("Book not found!");
            return;
        }

        if (!book.isIssued()) {

            System.out.println(
                    "Book is already available!"
            );

            return;
        }

        String result =
                library.returnBook(bookId);

        System.out.println(result);
    }

    // =========================================================
    // SHOW DUE BOOKS
    // =========================================================

    private void showDueBooks() {

        System.out.println();
        System.out.println(
                "----------- DUE BOOKS -----------"
        );

        // First update old issued transactions
        // to Overdue if their due date has passed.
        library.updateOverdueTransactions();

        ArrayList<Transaction> transactions =
                library.getDueTransactions();

        if (transactions == null ||
                transactions.isEmpty()) {

            System.out.println();
            System.out.println(
                    "No issued or overdue books found!"
            );

            return;
        }

        System.out.println();

        System.out.printf(
                "%-10s %-12s %-15s %-15s %-12s%n",
                "BOOK ID",
                "STUDENT ID",
                "ISSUE DATE",
                "DUE DATE",
                "STATUS"
        );

        System.out.println(
                "--------------------------------------------------------------------"
        );

        int issuedCount = 0;
        int overdueCount = 0;

        for (Transaction transaction :
                transactions) {

            if (transaction == null) {
                continue;
            }

            String status =
                    transaction.getStatus();

            if ("Issued".equalsIgnoreCase(status)) {

                issuedCount++;

            } else if ("Overdue".equalsIgnoreCase(status)) {

                overdueCount++;

            } else {

                continue;
            }

            System.out.printf(
                    "%-10d %-12d %-15s %-15s %-12s%n",
                    transaction.getBookId(),
                    transaction.getStudentId(),
                    transaction.getIssueDate(),
                    transaction.getDueDate(),
                    status
            );
        }

        System.out.println();

        System.out.println(
                "--------------------------------------------------------------------"
        );

        System.out.println(
                "Currently Issued : " + issuedCount
        );

        System.out.println(
                "Overdue          : " + overdueCount
        );

        System.out.println(
                "Total            : "
                        + (issuedCount + overdueCount)
        );
    }

    // =========================================================
    // DUE REMINDERS
    // =========================================================

    private void sendDueReminders() {

        System.out.println();
        System.out.println(
                "----------- DUE REMINDERS -----------"
        );

        System.out.println(
                "Checking overdue books..."
        );

        /*
         * IMPORTANT:
         *
         * sendOverdueReminders() must return int.
         *
         * Example:
         *
         * int count =
         *      OverdueReminderService.sendOverdueReminders();
         */

        int count =
                OverdueReminderService
                        .sendOverdueReminders();

        System.out.println();

        System.out.println(
                "Overdue reminder process completed."
        );

        System.out.println(
                "Reminder emails sent successfully: "
                        + count
        );

        System.out.println();

        System.out.println(
                "=========================================="
        );

        if (count > 0) {

            System.out.println(
                    "SUCCESS: "
                            + count
                            + " reminder email(s) sent."
            );

        } else {

            System.out.println(
                    "No reminder emails were sent."
            );
        }

        System.out.println(
                "=========================================="
        );
    }
}