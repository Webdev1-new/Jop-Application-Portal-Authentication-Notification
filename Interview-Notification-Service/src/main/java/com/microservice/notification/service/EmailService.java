package com.microservice.notification.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.microservice.notification.model.Interview;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	
	@Autowired
	JavaMailSender mailSender ; 
	
	public void sendNotificationToCandidate(Interview interview) throws MessagingException {
		
		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
		
		String body =
		        "<html>" +
		        "<body style='font-family:Arial,sans-serif'>" +
		        "<h2>Interview Invitation</h2>" +

		        "<p>Dear <b>" + "candidateName" + "</b>,</p>" +

		        "<p>Congratulations! Your interview has been scheduled.</p>" +

		        "<table>" +
		        "<tr><td><b>Company</b></td><td>" + "companyName" + "</td></tr>" +
		        "<tr><td><b>Position</b></td><td>" + "jobTitle" + "</td></tr>" +
		        "<tr><td><b>Date</b></td><td>" + "interviewDate" + "</td></tr>" +
		        "<tr><td><b>Time</b></td><td>" + "interviewTime" + "</td></tr>" +
		        "<tr><td><b>Mode</b></td><td>" + "mode" + "</td></tr>" +
		        "<tr><td><b>Meeting Link</b></td><td>" + "meetingLink" + "</td></tr>" +
		        "</table>" +

		        "<br>" +

		        "<p>Please join the meeting 10 minutes before the scheduled time.</p>" +

		        "<p>Best of luck for your interview!</p>" +

		        "<br>" +

		        "<p>Regards,<br>" +
		        "<b>" + "companyName" + " Recruitment Team</b></p>" +

		        "<hr>" +

		        "<small>This is an automated email. Please do not reply.</small>" +

		        "</body>" +
		        "</html>";

			
		helper.setSubject("Interview Scheduled");
		helper.setText(body, true);
		
		mailSender.send(message);
		
		
		
	}
}
