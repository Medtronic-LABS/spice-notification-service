package com.mdtlabs.coreplatform.notificationservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdtlabs.coreplatform.commonservice.common.exception.SpiceValidation;
import com.mdtlabs.coreplatform.commonservice.common.model.dto.InAppNotificationDTO;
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

}
