package com.EmailService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.mail.MessagingException;
import javax.mail.Session;
import java.io.UnsupportedEncodingException;
import java.util.Properties;

@SpringBootApplication
public class EmailServiceApplication {

	public static void main(String[] args) throws MessagingException, UnsupportedEncodingException {

		SpringApplication.run(EmailServiceApplication.class, args);
		System.out.println("Email service start successfully ");
		String smtpHostServer = "smtp.gmail.com";
		String emailId = "priyanshudhar@hotmail.com";
		Properties properties = System.getProperties();
		properties.put("mail.smtp.host", "smtp.gmail.com");
		Session session = Session.getInstance(properties,null);
		EmailUtil.sendEmail(session,emailId,"Welcome Email" , "Welcome to productService");

	}

}
