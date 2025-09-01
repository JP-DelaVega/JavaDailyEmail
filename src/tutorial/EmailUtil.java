package tutorial;

import java.io.File;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

public class EmailUtil {

	private static final String USERNAME = System.getenv("EMAIL_USER");
	private static final String PASSWORD = System.getenv("EMAIL_PASS");

	public static void sendEmail(String toEmail, String subject, String body, String attachmentPath) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "sandbox.smtp.mailtrap.io");
		props.put("mail.smtp.port", "2525");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(USERNAME, PASSWORD);
            }
        });

        try {
			// Create message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(USERNAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);

			// Create message body part
			BodyPart messageBodyPart = new MimeBodyPart();
			messageBodyPart.setText(body);

			// Create multipart container
			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(messageBodyPart);

			// Add attachment if provided
			if (attachmentPath != null && !attachmentPath.isEmpty()) {
				MimeBodyPart attachmentPart = new MimeBodyPart();
				attachmentPart.attachFile(new File(attachmentPath));
				multipart.addBodyPart(attachmentPart);
			}

			// Set content
			message.setContent(multipart);

			// Send email
            Transport.send(message);
            System.out.println("✅ Email sent to: " + toEmail);

		} catch (Exception e) {
            e.printStackTrace();
        }
    }
}
