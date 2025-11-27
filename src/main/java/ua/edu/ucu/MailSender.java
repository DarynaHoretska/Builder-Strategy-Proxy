package ua.edu.ucu;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.util.Properties;

import com.mailjet.client.resource.Message;


public class MailSender {
    public void sendMail(MailInfo mailInfo) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        Authenticator auth = new Authenticator() {
        @Override
        protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication("test@gmail.com","your_password");
        }
        };
        Session session = Session.getInstance(props, auth);

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("test@gmail.com"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse("mailinfo@gmail.com"));
            message.setSubject("Hello");
            message.setText(mailInfo.generate());

            Transport.send(message);
            System.out.println("Email sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Error sending email: " + e.getMessage());
        }

}
}
