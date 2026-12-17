import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Transaction {

    private Book book;
    private Student student;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private boolean returned;

    public Transaction(
            Book book,
            Student student,
            LocalDate issueDate,
            LocalDate dueDate) {

        this.book = book;
        this.student = student;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returned = false;
    }

    public Book getBook() {
        return book;
    }

    public int getBookId() {
        return book.getId();
    }

    public Student getStudent() {
        return student;
    }

    public int getStudentId() {
        return student.getId();
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public boolean isOverdue() {

        if (returned) {
            return false;
        }

        return LocalDate.now().isAfter(dueDate);
    }

    public String getStatus() {

        if (returned) {
            return "Returned";
        }

        if (isOverdue()) {
            return "Overdue";
        }

        return "Issued";
    }

    public long getDaysLeft() {

        return ChronoUnit.DAYS.between(
                LocalDate.now(),
                dueDate
        );
    }
}