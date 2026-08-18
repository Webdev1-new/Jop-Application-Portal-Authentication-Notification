package com.microservice.notification.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import com.microservice.notification.model.Interview;

import jakarta.mail.MessagingException;

@Service
public class InterviewNotificationService {

	@Autowired
	EmailService emailService;
	
	@RetryableTopic(attempts="4")
	@KafkaListener(topics="kafkademo" , groupId="sonu-grb")
	public void consumeMessages(Interview interviewDetails , @Header(KafkaHeaders.OFFSET) long offset) throws MessagingException {
		
		
		emailService.sendNotificationToCandidate(interviewDetails);
			
		/*
		 * if(offset>2) { throw new
		 * RuntimeException("Exception while consuming message :: " + "with offset::" +
		 * offset); } System.out.println("Successfully consumed messages" +
		 * "with offset ::" + offset);
		 */
	}
		
		
	@DltHandler
	public void listenDLT(Object message , @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
		@Header(KafkaHeaders.OFFSET) long offset) {
		System.out.println("DLT  received from topic :" + topic + "with offset :: " + offset + "with message" + message.toString());
	}
	

}
