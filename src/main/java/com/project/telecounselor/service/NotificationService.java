package com.project.telecounselor.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.project.telecounselor.model.dto.EmailDTO;
import com.project.telecounselor.model.entity.Notification;

/**
 * <p>
 * This an interface class for Notification module you can implemented this
 * class in any class.
 * </p>
 * 
 * @author VigneshKumar created on July 22, 2022
 *
 */
public interface NotificationService {
	/**
	 * <p>
	 * This method used to save a notification detail.
	 * </p>
	 * 
	 * @param notification
	 * @return notification Entity
	 * @throws Exception
	 */
	Notification saveNotification(Notification notification);

	/**
	 * <p>
	 * This method used to retrieve all notifications.
	 * </p>
	 * 
	 * @return List of Notification Entity
	 * @throws Exception
	 */
	List<Notification> getAllNotification();

	/**
	 * <p>
	 * This method used to update a notification account details.
	 * </p>
	 * 
	 * @param notification
	 * @return Notification Entity
	 * @throws Exception
	 */
	Notification updateNotification(Notification notification);

	/**
	 * <p>
	 * This method used to inactive a notification notification using id.
	 * </p>
	 * 
	 * @param notificationId
	 * @return Success Count
	 * @throws Exception
	 */
	int deleteNotificationById(long notificationId);

	/**
	 * <p>
	 * This method used to get a notification detail by id.
	 * </p>
	 * 
	 * @param notificationId
	 * @return notification Entity
	 * @throws Exception
	 */
	Notification getNotificationById(long notificationId);

	/**
	 * <p>
	 * This method used to get message and date by user email id.
	 * </p>
	 * 
	 * @param to_email
	 * @return notification Entity
	 * @throws Exception
	 */
	List<Map<String, Object>> getNotificationMessagesByUserMail(String toEmail);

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
	 * Execute method create new runnable thread for notification service.
	 * </p>
	 * 
	 * @param runnable
	 */
	void executeRunnable(Runnable runnable);

}