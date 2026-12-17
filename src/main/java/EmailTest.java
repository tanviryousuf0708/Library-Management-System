public class EmailTest {

    public static void main(String[] args) {

        System.out.println("Starting email test...");

        boolean result = EmailService.sendEmail(
                "tabassumjui2019@gmail.com",
                "Library Management System Test",
                "Hello!\n\nThis is a test email from my Java Library Management System."
        );

        if (result) {
            System.out.println("================================");
            System.out.println("EMAIL TEST SUCCESSFUL!");
            System.out.println("================================");
        } else {
            System.out.println("================================");
            System.out.println("EMAIL TEST FAILED!");
            System.out.println("================================");
        }
    }
}