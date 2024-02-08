package com.mdtlabs.coreplatform.notificationservice.service;

import java.util.List;

import com.mdtlabs.coreplatform.commonservice.common.model.dto.EmailDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.Notification;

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
	 * This method is used to save notification.
	 *
	 * @param notification - entity
	 * @return Notification - entity
	 */
	Notification saveNotification(Notification notification);

	/**
	 * This method is used to get all notification.
	 *
	 * @return List(Notification) - list of entity
	 */
	List<Notification> getAllNotification();

	/**
	 * This method is used to update notification.
	 *
	 * @param notification - entity
	 * @return Notification - entity
	 */
	Notification updateNotification(Notification notification);

	/**
	 * This method is used to delete notification by id.
	 *
	 * @param notificationId - id of the notification
	 * @return int - deleted id
	 */
	int deleteNotificationById(long notificationId);

	/**
	 * This method is used to get notification by id.
	 *
	 * @param notificationId - id of notification
	 * @return Notification - entity
	 */
	Notification getNotificationById(long notificationId);
	
	/**
	 * <p>
	 * Used to create notification when project is created, approval send, approved
	 * and rejected and send email to the respective head with project approval
	 * status.
	 * </p>
	 *
	 * @param email      - email for approval
	 * @param sendStatus - status of message
	 * @return String - success or error
	 */
	String createNotificationAndSendEmail(EmailDTO email, String sendStatus);

	/**
	 * <p>
	 * Execute method create new runnable thread for notification service.
	 * </p>
	 *
	 * @param runnable - runnable thread
	 */
	void executeRunnable(Runnable runnable);

}