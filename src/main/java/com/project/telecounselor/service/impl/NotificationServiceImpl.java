package com.project.telecounselor.service.impl;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.telecounselor.common.Constants;
import com.project.telecounselor.model.dto.EmailDTO;
import com.project.telecounselor.model.entity.Notification;
import com.project.telecounselor.repository.NotificationRepository;
import com.project.telecounselor.service.NotificationService;

/**
 * <p>
 * This service class contain all the business logic for notification module and
 * perform all the notification operation here.
 * </p>
 * 
 * @author VigneshKumar created on July 22, 2022
 */
@Service
public class NotificationServiceImpl implements NotificationService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NotificationServiceImpl.class);

	private ExecutorService executor;

	@Autowired
	private NotificationRepository notificationRepository;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Notification saveNotification(Notification notification) {
		return notificationRepository.save(notification);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<Notification> getAllNotification() {
		return notificationRepository.getAllNotification();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Notification updateNotification(Notification notification) {
		return notificationRepository.save(notification);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int deleteNotificationById(long notificationId) {
		return notificationRepository.updateNotificationStatusById(notificationId);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Notification getNotificationById(long notificationId) {
		return notificationRepository.getNotificationById(notificationId);
	}

	@Override
	public String createNotificationAndSendEmail(EmailDTO email, String sendStatus) {
		try {
			Notification notification = new Notification(email.getSubject(), email.getBody(), email.getToMails());
			notification.setStatus(Constants.ERROR.equalsIgnoreCase(sendStatus) ? Constants.NOTIFICAION_STATUS_FAILED
					: Constants.NOTIFICAION_STATUS_PROCESSED);
			if (null != saveNotification(notification)) {
				return Constants.SUCCESS;
			} else {
				LOGGER.info("Error while saving notification for email");
				return Constants.ERROR;
			}
		} catch (Exception error) {
			LOGGER.error("Error while sending email : " + error);
			return Constants.ERROR;
		}
	}

	/**
	 * <p>
	 * Create new thread from thread pool for executor object.
	 * </p>
	 */
	public NotificationServiceImpl() {
		executor = Executors.newCachedThreadPool();
	}

	/**
	 * {@inheritDoc}
	 */
	public void executeRunnable(Runnable runnable) {
		executor.execute(runnable);
	}

	@Override
	public List<Map<String, Object>> getNotificationMessagesByUserMail(String toEmail) {
		// TODO Auto-generated method stub
		return null;
	}
}