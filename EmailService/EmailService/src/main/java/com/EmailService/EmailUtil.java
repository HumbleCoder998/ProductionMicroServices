package com.EmailService;

import org.springframework.stereotype.Component;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;
import java.util.Date;

@Component
public class EmailUtil {
    public static void sendEmail(Session session ,  String to , String emailSubject , String emailBody) throws MessagingException, UnsupportedEncodingException {
        MimeMessage mimeMessage = new MimeMessage(session);
        mimeMessage.addHeader("Content-type","text/HTML ; charset=UTF-8");
        mimeMessage.addHeader("format","flowed");
        mimeMessage.addHeader("Content-Transfer-Encoding","8bit");
        mimeMessage.setFrom(new InternetAddress("priyanshudhar4@gmail.com","Priyanshu Dhar"));
        mimeMessage.setSubject(emailSubject,"UTF-8");
        mimeMessage.setText(emailBody,"UTF-8");
        mimeMessage.setSentDate(new Date());
        mimeMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to,false));
        System.out.println("Mail ready");
        Transport.send(mimeMessage);
        System.out.println("Mail sent successfully");


    }
}