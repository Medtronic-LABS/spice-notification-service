package com.mdtlabs.coreplatform.notificationservice.service;

import java.util.List;

import com.mdtlabs.coreplatform.commonservice.common.model.dto.InAppNotificationDTO;

/**
 * Interface for InappNotification service operations.
 * <p>
 * Defines the contract for services handling InappNotification operations. It includes creating and updating records,
 * retrieving a list of inappNotification based on criteria, and fetching inappNotification criteria based on a request.
 * </p>
 *
 * @author Dhanalakshmi Muniyan
 * Created on April 02, 2025.
 */
public interface InappNotificationService {

    /**
     * Creates InappNotification records.
     *
     * @param inAppNotifications list of inappNotification will be saved
     * @return
     */
    void saveInappNotifications(List<InAppNotificationDTO> inAppNotifications);

    /**
     * Updates InappNotificaation based on notification Id.
     *
     * @param notificationIds The unique identifier of the peer supervisor whose notifications need to be updated.
     * @return A SuccessResponse indicating whether the update operation was successful.
     */
    void updateInappNotificationStatus(List<Long> notificationIds);

    /**
     * Fetch InappNotification records where notificationId matches the given id.
     *
     * @param userId filter based on userdId;
     * @return List of InAppNotificationDTO entities
     */
    List<InAppNotificationDTO> fetchInappNotification(Long userId);
}
