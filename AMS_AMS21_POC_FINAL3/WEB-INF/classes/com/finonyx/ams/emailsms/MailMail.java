package com.finonyx.ams.emailsms;
import java.nio.charset.StandardCharsets;

import javax.mail.internet.MimeMessage;

import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.finonyx.log.ApplicationLogger;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
public class MailMail{
    private JavaMailSender mailSender;

    public void setMailSender(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public String sendMail(String msg,String mailid,String subject) throws MessagingException {
    	try{
    		info("-1-1-1--1-1-1-11-1-1");
    		info(mailid);
    		info(subject);
    	//info("sendMail");
    	 MimeMessage mime = this.mailSender.createMimeMessage();
    	 MimeMessageHelper helper = new MimeMessageHelper(mime, true);
    	 // helper.setFrom(from);
    	  helper.setTo(mailid);
    	  if(subject==null) {

    		  helper.setSubject("PROMOTIONS FROM FINONYX");
    	  }
    	  else {
    		  helper.setSubject(subject);
    	  }

    	  helper.setText(msg,true);
    	    this.mailSender.send(mime);
    	    return "Success";
}catch(Exception e){
	info(e.getMessage());
	e.printStackTrace();
	   return "Failure";
}

    }
    private static void info(String line) {

    	ApplicationLogger.log.info("INFO->" + line);
   }
}