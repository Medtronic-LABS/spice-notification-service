package com.project.telecounselor.service;

import java.util.List;
import java.util.Map;

import com.project.telecounselor.model.dto.EmailDTO;
import com.project.telecounselor.model.entity.EmailTemplate;

/**
 * <p>
 * This an interface class for email service you can implemented this class in any
 * class.
 * </p>
 * 
 * @author VigneshKumar created on July 22, 2022
 */
public interface EmailService {

	/**
	 * <p>
	 * Send email using notification service and implement new runnable thread.
	 * <p>
	 * 
	 * @param email
	 */
	boolean sendEmailNotification(EmailDTO email);

	/**
	 * <p>
	 * Send Email using smtp
	 * </p>
	 * 
	 * @param emailDto
	 * @return String
	 */
	boolean sendEmailUsingStmp(EmailDTO emailDto);

	/**
	 * <p>
	 * Get Email template entity based on type.
	 * </p>
	 * 
	 * @param type
	 * @returnEmail Template Entity
	 */
	EmailTemplate getEmailTemplate(String type);

	/**
	 * <p>
	 * Used to create notification when project is created, approval send, approved
	 * and rejected and send email to the respective head with project approval
	 * status.
	 * </p>
	 * 
	 * @param email      - email for approval
	 * @param sendStatus
	 * @return message - success or error
	 */
	String createNotificationAndSendEmail(EmailDTO email, String sendStatus);

	/**
	 * <p>
	 * Send custom email to users
	 * </p>
	 * 
	 * @param type
	 * @returnEmail Template Entity
	 */
	void sendCustomEmail(String toMail, String ccMails, String bccMails, String body, String type,
			String subject, boolean isHaveAttachment, List<String> fileNames, String bodyParseValue,
			String bodyParseName);
}
