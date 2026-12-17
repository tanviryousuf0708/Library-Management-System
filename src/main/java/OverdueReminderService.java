import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OverdueReminderService {

    public static int sendOverdueReminders() {

        String sql = """
        SELECT 
            i.student_id,
            s.name,
            s.email,
            i.book_id,
            i.issue_date,
            i.due_date
        FROM transactions i
        JOIN students s ON i.student_id = s.id
        WHERE i.due_date < CURDATE()
          AND i.status IN ('Issued', 'Overdue')
        """;

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            int count = 0;

            while (resultSet.next()) {

                int studentId =
                        resultSet.getInt("student_id");

                String studentName =
                        resultSet.getString("name");

                String email =
                        resultSet.getString("email");

                int bookId =
                        resultSet.getInt("book_id");

                String issueDate =
                        resultSet.getString("issue_date");

                String dueDate =
                        resultSet.getString("due_date");

                System.out.println("--------------------------------");
                System.out.println("Student ID: " + studentId);
                System.out.println("Student Name: " + studentName);
                System.out.println("Email: " + email);
                System.out.println("Book ID: " + bookId);
                System.out.println("Issue Date: " + issueDate);
                System.out.println("Due Date: " + dueDate);

                // Check if email exists
                if (email == null || email.trim().isEmpty()) {

                    System.out.println(
                            "No email address found. Skipping..."
                    );

                    continue;
                }

                String subject =
                        "Library Book Overdue Reminder";

                String message =
                        "Dear " + studentName + ",\n\n" +
                                "This is a reminder from the Library Management System.\n\n" +
                                "You have not returned the following book:\n\n" +
                                "Book ID: " + bookId + "\n" +
                                "Issue Date: " + issueDate + "\n" +
                                "Due Date: " + dueDate + "\n\n" +
                                "Please return the book as soon as possible.\n\n" +
                                "Thank you.\n" +
                                "Library Management System";

                boolean sent =
                        EmailService.sendEmail(
                                email,
                                subject,
                                message
                        );

                if (sent) {

                    System.out.println(
                            "Reminder email sent successfully!"
                    );

                    count++;

                } else {

                    System.out.println(
                            "Failed to send reminder email."
                    );
                }
            }

            System.out.println("--------------------------------");
            System.out.println(
                    "Total reminder emails sent: " + count
            );

            return count;

        } catch (Exception e) {

            System.out.println(
                    "Error sending overdue reminders:"
            );

            e.printStackTrace();

            return 0;
        }
    }
}