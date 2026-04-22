package com.linkcode.Library;

import java.time.LocalDate;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;



public class EmailService{
	
	private final static String senderMail="mansikeskar5@gmail.com";
	private final static String senderPass="bwib iegb xhma kupg\r\n";
	
	public static String sendBookConfirmation(String email, Books book,int days) {

        String title = "Library Book Issue Confirmation";
        
        double total = book.getPrice() * days;

        String body = "Respected User,\n\n" +
                "Book Id : " + book.getId() + "\n" +
                "Book Name : " + book.getName() + "\n" +
                "Author : " + book.getAuthorName() + "\n" +
                "Price per Day : " + book.getPrice() + "\n" +
                "No of Days : " + days + "\n" +
                "Total Bill : " + total + "\n\n" +
                "Issue Date : " + LocalDate.now() + "\n" +
                "Return Date : " + LocalDate.now().plusDays(days);
        // properties
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");

        // session
        Session session = Session.getInstance(properties, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderMail, senderPass);
            }
        });
        try {

            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(senderMail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
            message.setSubject(title);
            message.setText(body);

            Transport.send(message);

            System.out.println("Email sent successfully to " + email);

        } catch (Exception e) {
            e.printStackTrace();
        }
		return body;
	} 
	
}