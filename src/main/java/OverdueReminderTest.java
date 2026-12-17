public class OverdueReminderTest {

    public static void main(String[] args) {

        System.out.println("Checking overdue books...");

        OverdueReminderService.sendOverdueReminders();

        System.out.println("Overdue reminder process completed.");
    }
}