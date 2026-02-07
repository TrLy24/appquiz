package SERVER.HELPER;

import SERVER.DTO.ContainerMessage;
import SERVER.DTO.UserDTO;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.xml.bind.DatatypeConverter;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Properties;
import java.util.Random;

public class SendEmail {

//    public static void write(Object obj) throws IOException {
//        Constants.oos.writeObject(obj);
//        Constants.oos.flush();
//    }


    public static ContainerMessage sendMail(UserDTO user) throws Exception {
        Properties prop = new Properties();
        prop.put("mail.smtp.auth", true);
        prop.put("mail.smtp.starttls.enable", "true");
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "587");
        prop.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        String email = "lyptt.23itb@vku.udn.vn";

        String password = "wqiukmirejnymrtr";
        Session session = Session.getInstance(prop, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(email, password);
            }
        });
        ContainerMessage container = prepareMessage(session, email, user);
        Transport.send(container.getMessage());
        return container;

    }

    //Tra ve ket qua mess trong mail
    public static String getTextFromMessage(Message message) throws MessagingException, IOException {
        String result = "";
        if (message.isMimeType("text/plain")) {
            result = message.getContent().toString();
        } else if (message.isMimeType("multipart/*")) {
            MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
            result = getTextFromMimeMultipart(mimeMultipart);
        }
        return result;
    }


    public static String getTextFromMimeMultipart(
            MimeMultipart mimeMultipart) throws MessagingException, IOException {
        String result = "";
        int count = mimeMultipart.getCount();
        for (int i = 0; i < count; i++) {
            BodyPart bodyPart = mimeMultipart.getBodyPart(i);
            if (bodyPart.isMimeType("text/plain")) {
                result = result + "\n" + bodyPart.getContent();
                break; // without break same text appears twice in my tests
            } else if (bodyPart.isMimeType("text/html")) {
                String html = (String) bodyPart.getContent();
                result = result + "\n" + org.jsoup.Jsoup.parse(html).text();
            } else if (bodyPart.getContent() instanceof MimeMultipart) {
                result = result + getTextFromMimeMultipart((MimeMultipart) bodyPart.getContent());
            }
        }
        return result;
    }

    public static ContainerMessage prepareMessage(Session session, String email, UserDTO user) throws Exception {
        String OTP=getRandomNumberString();
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(email));
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(user.getEmail()));
        message.setSubject("\"Your One-Time Password (OTP) for Quiz App Registration");
        message.setText("Dear "+user.getName()+",\n" +
                "\n" +
                "Thank you for choosing to register for our Quiz App. To complete your registration, please use the following One-Time Password (OTP):\n" +
                "\n" +
                "\n" +
                "OTP: "+OTP+"\n" +
                "\n" +
                "\n" +
                "Please enter this OTP in the registration form to verify your account. This OTP is valid for a single use and will expire in  5 minutes.\n" +
                "\n" +
                "If you did not initiate this registration or have any concerns, please contact our support team immediately.\n" +
                "\n" +
                "We're excited to have you join our community of quiz enthusiasts. If you have any questions or need assistance, don't hesitate to reach out to our support team at minhtrung4367@gmail.com.\n" +
                "\n" +
                "Best regards,");
        ContainerMessage container=new ContainerMessage(message,OTP);
        return container;
    }

    public static String getRandomNumberString() {
        Random rnd = new Random();
        int number = rnd.nextInt(999999);
        return String.format("%06d", number);
    }

    public static String encriptMD5(String password) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(password.getBytes());
        byte[] digest = md.digest();
        String myHash = DatatypeConverter
                .printHexBinary(digest).toUpperCase();
        return myHash;
    }

    public static boolean verifyPasswordMD5(String inputPassword, String hashPassWord)
            throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(inputPassword.getBytes());
        byte[] digest = md.digest();
        String myChecksum = DatatypeConverter
                .printHexBinary(digest).toUpperCase();
        return hashPassWord.equals(myChecksum);
    }
    public static void main(String args[]) throws Exception{
        //sendMail("lenhan0029@gmail.com");
    }
    
}
