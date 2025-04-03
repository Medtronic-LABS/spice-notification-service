package com.mdtlabs.coreplatform.notificationservice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdtlabs.coreplatform.commonservice.common.exception.SpiceValidation;
import com.mdtlabs.coreplatform.commonservice.common.model.dto.InAppNotificationDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.dto.SearchRequestDTO;
import com.mdtlabs.coreplatform.notificationservice.message.SuccessCode;
import com.mdtlabs.coreplatform.notificationservice.message.SuccessResponse;
import com.mdtlabs.coreplatform.notificationservice.service.InappNotificationService;

/**
 * Controller for handling InappNotification operations.
 * <p>
 * This controller provides endpoints for creating, updating, and retrieving inappNotification records
 * It interacts with the {@link InappNotificationService} to perform these operations.
 * </p>
 *
 * @author Dhanalakshmi Muniyan
 * Created on April 02, 2025.
 */
@RestController
@RequestMapping("/inapp-notification")
public class InappNotificationController {

    private final InappNotificationService inappNotificationService;

    public InappNotificationController(InappNotificationService inappNotificationService) {
        this.inappNotificationService = inappNotificationService;
    }

    /**
     * Creates InappNotification records.
     *
     * @param inAppNotifications list of inappNotification will be saved
     * @return
     */
    @PostMapping("/create")
    public void createInAppNotifications(@RequestBody List<InAppNotificationDTO> inAppNotifications) {
        if(inAppNotifications.isEmpty()) {
            throw new SpiceValidation(20009);
        }
        inappNotificationService.saveInappNotifications(inAppNotifications);
    }

    /**
     * Fetch InappNotification records where notificationId matches the given id.
     *
     * @param searchRequestDTO filter based on isviewed option and userdId;
     * @return List of InAppNotificationDTO entities
     */
    @PostMapping("/list")
    public SuccessResponse<InAppNotificationDTO> fetchInappNotificationByUserId(@RequestBody SearchRequestDTO searchRequestDTO) {
        List<InAppNotificationDTO> inAppNotificationDTOS = inappNotificationService.fetchInappNotification(searchRequestDTO.getUserId());
        return new SuccessResponse<>(
                SuccessCode.GET_INAPPNOTIFICATION_LIST, inAppNotificationDTOS, inAppNotificationDTOS.size(), HttpStatus.OK
        );
    }


    /**
     * Updates InappNotificaation based on notification Id.
     *
     * @param searchRequestDTO The unique identifier notification ids.
     * @return A SuccessResponse indicating whether the update operation was successful.
     */
    @PostMapping("/clear")
    public SuccessResponse<String> updateInappNotificationStatus(@RequestBody SearchRequestDTO searchRequestDTO) {
        inappNotificationService.updateInappNotificationStatus(searchRequestDTO.getIds());
        return new SuccessResponse<>(SuccessCode.UPDATE_INAPPNOTIFICATION, HttpStatus.OK);
    }
}
