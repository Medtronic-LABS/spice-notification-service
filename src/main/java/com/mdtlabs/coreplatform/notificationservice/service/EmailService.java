package com.mdtlabs.coreplatform.notificationservice.service;

import java.util.List;

import com.mdtlabs.coreplatform.commonservice.common.model.dto.EmailDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.EmailTemplate;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.OutBoundEmail;

/**
 * <p>
 * This an interface class for email service you can implemented this class in
 * any class.
 * </p>
 *
 * @author VigneshKumar created on July 22, 2022
 */
public interface EmailService {

	/**
	 * Send email using notification service and implement new runnable thread.
	 *
	 * @param email - email entity
	 * @return boolean - response of email sent or not
	 */
	boolean sendEmailNotification(EmailDTO email);

	/**
	 * This method is used to send email using smtp.
	 *
	 * @param emailDto - email dto
	 * @return boolean - response of email sent or not
	 */
	boolean sendEmailUsingStmp(EmailDTO emailDto);

	/**
	 * This method is used to get email template.
	 *
	 * @param type - template param
	 * @param appType - application type
	 * @return EmailTemplate - template entity
	 */
	EmailTemplate getEmailTemplate(String type, String appType);

	/**
	 * <p>
	 * Used to create notification when project is created, approval send, approved
	 * and rejected and send email to the respective head with project approval
	 * status.
	 * </p>
	 *
	 * @param email      - email for approval
	 * @param sendStatus - status of email
	 * @return message - success or error
	 */
	String createNotificationAndSendEmail(EmailDTO email, String sendStatus);

	/**
	 * Creates a outboundemails.
	 *
	 * @param outBoundEmail - out bound email
	 * @return OutBoundEmail - out bound email entity
	 */
	public OutBoundEmail createOutBoundEmail(OutBoundEmail outBoundEmail);

	/**
	 * Updates the outbound email.
	 *
	 * @param outBoundEmails - list of out bound emails
	 * @return List(OutBoundEmail) - list of out bound emails
	 */
	public List<OutBoundEmail> updateOutBoundEmails(List<OutBoundEmail> outBoundEmails);

	/**
	 * Get outbound email.
	 *
	 * @return list of OutBoundEmail
	 */
	List<OutBoundEmail> getOutBoundEmails();

}
