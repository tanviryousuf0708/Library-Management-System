import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailService {

    // Your Gmail address
    private static final String SENDER_EMAIL = "tanviryousuf0708@gmail.com";

    // Gmail App Password
    private static final String APP_PASSWORD = "soir mdwi dfhw cibp";

    public static boolean sendEmail(
            String recipientEmail,
            String subject,
            String messageText) {

        try {

            Properties properties = new Properties();

            properties.put("mail.smtp.host", "smtp.gmail.com");
            properties.put("mail.smtp.port", "587");
            properties.put("mail.smtp.auth", "true");
            properties.put("mail.smtp.starttls.enable", "true");

            Session session = Session.getInstance(
                    properties,
                    new Authenticator() {
                        @Override
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(
                                    SENDER_EMAIL,
                                    APP_PASSWORD
                            );
                        }
                    }
            );

            Message message = new MimeMessage(session);

            message.setFrom(
                    new InternetAddress(SENDER_EMAIL)
            );

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(recipientEmail)
            );

            message.setSubject(subject);

            message.setText(messageText);

            Transport.send(message);

            System.out.println(
                    "Email sent successfully to: " + recipientEmail
            );

            return true;

        } catch (MessagingException e) {

            System.out.println("Email sending failed!");
            e.printStackTrace();

            return false;
        }
    }
}
