import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Student> students;
    private ArrayList<Transaction> issuedBooks;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public Library() {

        books = new ArrayList<>();
        students = new ArrayList<>();
        issuedBooks = new ArrayList<>();

        loadBooksFromDatabase();
        loadStudentsFromDatabase();
        loadTransactionsFromDatabase();
    }

    // =========================================================
    // LOAD BOOKS FROM DATABASE
    // =========================================================

    private void loadBooksFromDatabase() {

        books.clear();

        String sql =
                "SELECT id, title, author, issued FROM books";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                int id =
                        resultSet.getInt("id");

                String title =
                        resultSet.getString("title");

                String author =
                        resultSet.getString("author");

                boolean issued =
                        resultSet.getBoolean("issued");

                Book book =
                        new Book(
                                id,
                                title,
                                author
                        );

                if (issued) {
                    book.issueBook();
                }

                books.add(book);
            }

            System.out.println(
                    "Books loaded from database: "
                            + books.size()
            );

        } catch (SQLException e) {

            System.out.println(
                    "Error loading books from database:"
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // LOAD STUDENTS FROM DATABASE
    // =========================================================

    private void loadStudentsFromDatabase() {

        students.clear();

        String sql =
                "SELECT id, name, email FROM students";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                int id =
                        resultSet.getInt("id");

                String name =
                        resultSet.getString("name");

                String email =
                        resultSet.getString("email");

                Student student =
                        new Student(
                                id,
                                name,
                                email
                        );

                students.add(student);
            }

            System.out.println(
                    "Students loaded from database: "
                            + students.size()
            );

        } catch (SQLException e) {

            System.out.println(
                    "Error loading students from database:"
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // LOAD TRANSACTIONS FROM DATABASE
    // =========================================================

    private void loadTransactionsFromDatabase() {

        issuedBooks.clear();

        String sql = """
                SELECT
                    t.book_id,
                    t.student_id,
                    t.issue_date,
                    t.due_date,
                    t.status,
                    b.id AS b_id,
                    b.title,
                    b.author,
                    s.id AS s_id,
                    s.name,
                    s.email
                FROM transactions t
                JOIN books b
                    ON t.book_id = b.id
                JOIN students s
                    ON t.student_id = s.id
                WHERE t.status IN ('Issued', 'Overdue')
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                int bookId =
                        resultSet.getInt("book_id");

                int studentId =
                        resultSet.getInt("student_id");

                LocalDate issueDate =
                        resultSet.getDate("issue_date")
                                .toLocalDate();

                LocalDate dueDate =
                        resultSet.getDate("due_date")
                                .toLocalDate();

                String status =
                        resultSet.getString("status");

                // -----------------------------------------
                // Create Book object
                // -----------------------------------------

                Book book =
                        searchBook(bookId);

                if (book == null) {

                    book =
                            new Book(
                                    resultSet.getInt("b_id"),
                                    resultSet.getString("title"),
                                    resultSet.getString("author")
                            );

                    books.add(book);
                }

                // Make sure issued book is marked issued
                if (!book.isIssued()) {
                    book.issueBook();
                }

                // -----------------------------------------
                // Create Student object
                // -----------------------------------------

                Student student =
                        searchStudent(studentId);

                if (student == null) {

                    student =
                            new Student(
                                    resultSet.getInt("s_id"),
                                    resultSet.getString("name"),
                                    resultSet.getString("email")
                            );

                    students.add(student);
                }

                // -----------------------------------------
                // Create Transaction
                // -----------------------------------------

                Transaction transaction =
                        new Transaction(
                                book,
                                student,
                                issueDate,
                                dueDate
                        );

                // If database says Returned
                // it should not normally be loaded,
                // but this protects the object.
                if ("Returned".equalsIgnoreCase(status)) {
                    transaction.setReturned(true);
                }

                issuedBooks.add(transaction);
            }

            System.out.println(
                    "Transactions loaded from database: "
                            + issuedBooks.size()
            );

        } catch (SQLException e) {

            System.out.println(
                    "Error loading transactions from database:"
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // BOOK SECTION
    // =========================================================

    public void addBook(Book book) {

        if (book == null) {
            return;
        }

        String sql =
                "INSERT INTO books (id, title, author, issued) "
                        + "VALUES (?, ?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    book.getId()
            );

            statement.setString(
                    2,
                    book.getTitle()
            );

            statement.setString(
                    3,
                    book.getAuthor()
            );

            statement.setBoolean(
                    4,
                    book.isIssued()
            );

            statement.executeUpdate();

            books.add(book);

            System.out.println(
                    "Book added successfully!"
            );

        } catch (SQLException e) {

            System.out.println(
                    "Failed to add book:"
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // REMOVE BOOK
    // =========================================================

    public boolean removeBook(int id) {

        Book book =
                searchBook(id);

        if (book == null) {
            return false;
        }

        if (book.isIssued()) {
            return false;
        }

        String sql =
                "DELETE FROM books WHERE id = ?";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rows =
                    statement.executeUpdate();

            if (rows > 0) {

                books.remove(book);

                return true;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error removing book:"
            );

            e.printStackTrace();
        }

        return false;
    }

    // =========================================================
    // SEARCH BOOK BY ID
    // =========================================================

    public Book searchBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    // =========================================================
    // SEARCH BOOK BY TITLE
    // =========================================================

    public ArrayList<Book> searchByTitle(
            String title) {

        ArrayList<Book> result =
                new ArrayList<>();

        if (title == null) {
            return result;
        }

        String search =
                title.toLowerCase().trim();

        for (Book book : books) {

            if (book.getTitle()
                    .toLowerCase()
                    .contains(search)) {

                result.add(book);
            }
        }

        return result;
    }

    // =========================================================
    // STUDENT SECTION
    // =========================================================

    public void addStudent(Student student) {

        if (student == null) {
            return;
        }

        String sql =
                "INSERT INTO students (id, name, email) "
                        + "VALUES (?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    student.getId()
            );

            statement.setString(
                    2,
                    student.getName()
            );

            statement.setString(
                    3,
                    student.getEmail()
            );

            statement.executeUpdate();

            students.add(student);

            System.out.println(
                    "Student added successfully!"
            );

        } catch (SQLException e) {

            System.out.println(
                    "Failed to add student:"
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // SEARCH STUDENT
    // =========================================================

    public Student searchStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // =========================================================
    // ISSUE BOOK
    // =========================================================

    public String issueBook(
            int bookId,
            int studentId) {

        Book book =
                searchBook(bookId);

        Student student =
                searchStudent(studentId);

        if (book == null) {
            return "Book not found!";
        }

        if (student == null) {
            return "Student not found!";
        }

        if (book.isIssued()) {
            return "Book is already issued!";
        }

        LocalDate issueDate =
                LocalDate.now();

        LocalDate dueDate =
                issueDate.plusDays(14);

        Connection connection = null;

        try {

            connection =
                    DatabaseConnection.getConnection();

            connection.setAutoCommit(false);

            // -----------------------------------------
            // Update book
            // -----------------------------------------

            String updateBook =
                    "UPDATE books "
                            + "SET issued = TRUE "
                            + "WHERE id = ?";

            try (PreparedStatement statement =
                         connection.prepareStatement(
                                 updateBook)) {

                statement.setInt(
                        1,
                        bookId
                );

                statement.executeUpdate();
            }

            // -----------------------------------------
            // Insert transaction
            // -----------------------------------------

            String insertTransaction =
                    """
                    INSERT INTO transactions
                    (book_id, student_id, issue_date, due_date, status)
                    VALUES (?, ?, ?, ?, 'Issued')
                    """;

            try (PreparedStatement statement =
                         connection.prepareStatement(
                                 insertTransaction)) {

                statement.setInt(
                        1,
                        bookId
                );

                statement.setInt(
                        2,
                        studentId
                );

                statement.setDate(
                        3,
                        java.sql.Date.valueOf(
                                issueDate
                        )
                );

                statement.setDate(
                        4,
                        java.sql.Date.valueOf(
                                dueDate
                        )
                );

                statement.executeUpdate();
            }

            connection.commit();

            // -----------------------------------------
            // Update Java objects
            // -----------------------------------------

            book.issueBook();

            Transaction transaction =
                    new Transaction(
                            book,
                            student,
                            issueDate,
                            dueDate
                    );

            issuedBooks.add(transaction);

            return "SUCCESS|"
                    + book.getId() + "|"
                    + book.getTitle() + "|"
                    + student.getId() + "|"
                    + student.getName() + "|"
                    + issueDate + "|"
                    + dueDate;

        } catch (SQLException e) {

            if (connection != null) {

                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            System.out.println(
                    "Error issuing book:"
            );

            e.printStackTrace();

            return "Failed to issue book.";

        } finally {

            if (connection != null) {

                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // =========================================================
    // RETURN BOOK
    // =========================================================

    public String returnBook(int bookId) {

        Book book =
                searchBook(bookId);

        if (book == null) {
            return "Book not found!";
        }

        if (!book.isIssued()) {
            return "Book is already available!";
        }

        Connection connection = null;

        try {

            connection =
                    DatabaseConnection.getConnection();

            connection.setAutoCommit(false);

            // -----------------------------------------
            // Update book
            // -----------------------------------------

            String updateBook =
                    "UPDATE books "
                            + "SET issued = FALSE "
                            + "WHERE id = ?";

            try (PreparedStatement statement =
                         connection.prepareStatement(
                                 updateBook)) {

                statement.setInt(
                        1,
                        bookId
                );

                statement.executeUpdate();
            }

            // -----------------------------------------
            // Update transaction
            // -----------------------------------------

            String updateTransaction =
                    """
                    UPDATE transactions
                    SET status = 'Returned'
                    WHERE book_id = ?
                    AND status IN ('Issued', 'Overdue')
                    """;

            try (PreparedStatement statement =
                         connection.prepareStatement(
                                 updateTransaction)) {

                statement.setInt(
                        1,
                        bookId
                );

                statement.executeUpdate();
            }

            connection.commit();

            // -----------------------------------------
            // Update Java objects
            // -----------------------------------------

            book.returnBook();

            for (Transaction transaction :
                    issuedBooks) {

                if (transaction.getBook().getId()
                        == bookId
                        && !transaction.isReturned()) {

                    transaction.setReturned(true);
                    break;
                }
            }

            return "Book returned successfully!";

        } catch (SQLException e) {

            if (connection != null) {

                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            System.out.println(
                    "Error returning book:"
            );

            e.printStackTrace();

            return "Failed to return book.";

        } finally {

            if (connection != null) {

                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // =========================================================
    // UPDATE OVERDUE TRANSACTIONS
    // =========================================================

    public void updateOverdueTransactions() {

        String sql =
                """
                UPDATE transactions
                SET status = 'Overdue'
                WHERE due_date < CURDATE()
                AND status = 'Issued'
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            int updated =
                    statement.executeUpdate();

            if (updated > 0) {

                System.out.println(
                        updated
                                + " transaction(s) marked as Overdue."
                );
            }

            // Reload transactions so the
            // ArrayList stays synchronized.
            loadBooksFromDatabase();
            loadTransactionsFromDatabase();

        } catch (SQLException e) {

            System.out.println(
                    "Error updating overdue transactions:"
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // GET ACTIVE ISSUES
    // =========================================================

    public ArrayList<Transaction> getActiveIssues() {

        loadTransactionsFromDatabase();

        ArrayList<Transaction> result =
                new ArrayList<>();

        for (Transaction transaction :
                issuedBooks) {

            if (!transaction.isReturned()) {
                result.add(transaction);
            }
        }

        return result;
    }

    // =========================================================
    // GET DUE TRANSACTIONS
    // =========================================================

    public ArrayList<Transaction> getDueTransactions() {

        // Make sure database status is current.
        updateOverdueTransactions();

        ArrayList<Transaction> result =
                new ArrayList<>();

        for (Transaction transaction :
                issuedBooks) {

            if (transaction == null) {
                continue;
            }

            if (transaction.isReturned()) {
                continue;
            }

            result.add(transaction);
        }

        return result;
    }

    // =========================================================
    // GET OVERDUE RECORDS
    // =========================================================

    public ArrayList<Transaction> getOverdueRecords() {

        updateOverdueTransactions();

        ArrayList<Transaction> result =
                new ArrayList<>();

        for (Transaction transaction :
                issuedBooks) {

            if (transaction != null
                    && transaction.isOverdue()) {

                result.add(transaction);
            }
        }

        return result;
    }

    // =========================================================
    // COUNT OVERDUE STUDENTS
    // =========================================================

    public int getOverdueStudentCount() {

        updateOverdueTransactions();

        Set<Integer> studentIds =
                new HashSet<>();

        for (Transaction transaction :
                issuedBooks) {

            if (transaction != null
                    && transaction.isOverdue()) {

                studentIds.add(
                        transaction
                                .getStudent()
                                .getId()
                );
            }
        }

        return studentIds.size();
    }

    // =========================================================
    // GET BOOKS
    // =========================================================

    public ArrayList<Book> getBooks() {

        return books;
    }

    // =========================================================
    // GET STUDENTS
    // =========================================================

    public ArrayList<Student> getStudents() {

        return students;
    }

    // =========================================================
    // GET ISSUED BOOKS
    // =========================================================

    public ArrayList<Transaction> getIssuedBooks() {

        return issuedBooks;
    }
}