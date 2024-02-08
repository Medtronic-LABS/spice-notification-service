package com.mdtlabs.coreplatform.notificationservice.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdtlabs.coreplatform.commonservice.common.Constants;
import com.mdtlabs.coreplatform.commonservice.common.model.dto.NotificationDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.Notification;
import com.mdtlabs.coreplatform.notificationservice.message.SuccessCode;
import com.mdtlabs.coreplatform.notificationservice.message.SuccessResponse;
import com.mdtlabs.coreplatform.notificationservice.service.NotificationService;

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
public class NotificationController {

	@Autowired
	private NotificationService notificatonService;
	
	private ModelMapper modelMapper = new ModelMapper();

	/**
	 * <p>
	 * Add new notification for some action privileges.
	 * </p>
	 *
	 * @param notification - notification entity
	 * @return Notification Entity
	 */
	@PostMapping
    public SuccessResponse<Notification> saveNotification(@RequestBody NotificationDTO notificationDto) {
        return new SuccessResponse<>(SuccessCode.NOTIFICATION_SAVE,
                notificatonService.saveNotification(modelMapper.map(notificationDto, Notification.class)),
                HttpStatus.OK);
    }

	/**
	 * <p>
	 * Retrieve all the notification detail list.
	 * </p>
	 *
	 * @return List of Notification Entity
	 */
	@GetMapping
	public SuccessResponse<Notification> getAllNotification() {
		return new SuccessResponse<>(SuccessCode.GET_NOTIFICATIONS, notificatonService.getAllNotification(),
				HttpStatus.OK);
	}

	/**
	 * <p>
	 * Update Notification details like change the name.
	 * </p>
	 *
	 * @param notification - notification entity
	 * @return Notification Entity
	 */
	@PutMapping
    public SuccessResponse<Notification> updateNotification(@RequestBody NotificationDTO notificationDto) {
        return new SuccessResponse<>(SuccessCode.NOTIFICATION_UPDATE,
                notificatonService.updateNotification(modelMapper.map(notificationDto, Notification.class)),
                HttpStatus.OK);
    }

	/**
	 * <p>
	 * Inactive the notification by id.
	 * </p>
	 *
	 * @param notificationId - notification id to be deleted
	 */
	@PostMapping(value = "/{notificationId}")
	public SuccessResponse<Notification> deleteNotificationById(
		@PathVariable(value = Constants.NOTIFICATION_ID) long notificationId) {
		return new SuccessResponse<>(SuccessCode.NOTIFICATION_DELETE,
				notificatonService.deleteNotificationById(notificationId), HttpStatus.OK);
	}

	/**
	 * <p>
	 * Retrieve Notification detail using their id.
	 * </p>
	 *
	 * @return Notification Entity
	 */
	@GetMapping(value = "/{notificationId}")
	public SuccessResponse<Notification> getNotificationById(
		@PathVariable(value = Constants.NOTIFICATION_ID) long notificationId) {
		return new SuccessResponse<>(SuccessCode.GET_NOTIFICATION,
				notificatonService.getNotificationById(notificationId), HttpStatus.OK);
	}

}