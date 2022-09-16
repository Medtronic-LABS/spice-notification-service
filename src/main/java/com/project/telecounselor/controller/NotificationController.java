package com.project.telecounselor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.project.telecounselor.message.SuccessCode;
import com.project.telecounselor.message.SuccessResponse;
import com.project.telecounselor.model.entity.Notification;
import com.project.telecounselor.service.NotificationService;

import io.swagger.annotations.Api;

/**
 * <p>
 * Notification Controller used to perform any action related to Email
 * notification track like read and write.
 * </p>
 * 
 * @author Vigneshkumar created on 22 July 2022
 *
 */
@RestController
@RequestMapping(value = "/notification")
@Api(basePath = "/notification", value = "master_data", description = "notification related APIs", produces = "application/json")
public class NotificationController {

	@Autowired
	private NotificationService notificatonService;

	/**
	 * <p>
	 * Add new notification for some action privileges.
	 * </p>
	 * 
	 * @param notification
	 * @return Notification Entity
	 */
	@RequestMapping(method = RequestMethod.POST)
	public SuccessResponse<Notification> saveNotification(@RequestBody Notification notification) {
		return new SuccessResponse<Notification>(SuccessCode.NOTIFICATION_SAVE,
				notificatonService.saveNotification(notification), HttpStatus.OK);
	}

	/**
	 * <p>
	 * Retrieve all the notification detail list.
	 * </p>
	 * 
	 * @return List of Notification Entity
	 */
	@RequestMapping(method = RequestMethod.GET)
	public SuccessResponse<Notification> getAllNotification() {
		return new SuccessResponse<Notification>(SuccessCode.GET_NOTIFICATIONS, notificatonService.getAllNotification(),
				HttpStatus.OK);
	}

	/**
	 * <p>
	 * Update Notification details like change the name.
	 * </p>
	 * 
	 * @param notification
	 * @return Notification Entity
	 */
	@RequestMapping(method = RequestMethod.PUT)
	public SuccessResponse<Notification> updateNotification(@RequestBody Notification notification) {
		return new SuccessResponse<Notification>(SuccessCode.NOTIFICATION_UPDATE,
				notificatonService.updateNotification(notification), HttpStatus.OK);
	}

	/**
	 * <p>
	 * Inactive the notification by id.
	 * </p>
	 * 
	 * @param notificationId
	 */
	@RequestMapping(value = "/{notificationId}", method = RequestMethod.DELETE)
	public SuccessResponse<Notification> deleteNotificationById(
			@PathVariable(value = "notificationId") long notificationId) {
		return new SuccessResponse<Notification>(SuccessCode.NOTIFICATION_DELETE,
				notificatonService.deleteNotificationById(notificationId), HttpStatus.OK);
	}

	/**
	 * <p>
	 * Retrieve Notification detail using their id.
	 * </p>
	 * 
	 * @return Notification Entity
	 */
	@RequestMapping(value = "/{notificationId}", method = RequestMethod.GET)
	public SuccessResponse<Notification> getNotificationById(
			@PathVariable(value = "notificationId") long notificationId) {
		return new SuccessResponse<Notification>(SuccessCode.GET_NOTIFICATION,
				notificatonService.getNotificationById(notificationId), HttpStatus.OK);
	}

	/**
	 * <p>
	 * Get notification message and time
	 * </p>
	 * 
	 * @param to_email
	 * @return Notification Entity
	 * @throws Exception
	 */
	@RequestMapping(value = "/messages/{to_email}", method = RequestMethod.GET)
	public SuccessResponse<Notification> getNotificationMessagesByUserMail(
			@PathVariable(value = "to_email") String to_email) {
		return new SuccessResponse<Notification>(SuccessCode.NOTIFICATION_MESSAGE_GET,
				notificatonService.getNotificationMessagesByUserMail(to_email), HttpStatus.OK);
	}

}