package com.mdtlabs.coreplatform.notificationservice.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import com.mdtlabs.coreplatform.commonservice.common.Constants;
import com.mdtlabs.coreplatform.commonservice.common.model.dto.InAppNotificationDTO;
import com.mdtlabs.coreplatform.notificationservice.repository.InappNotificationRepository;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.InAppNotification;
import com.mdtlabs.coreplatform.notificationservice.service.InappNotificationService;

/**
 * <p>
 * This class is a service class to perform operation on inappNotification
 * operations.
 * </p>
 *
 * @author Dhanalakshmi Muniyan Created on April 02, 2025.
 */
@Service
public class InappNotificationServiceImpl implements InappNotificationService {

    private final InappNotificationRepository inappNotificationRepository;

    public InappNotificationServiceImpl(InappNotificationRepository inappNotificationRepository) {
        this.inappNotificationRepository = inappNotificationRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void saveInappNotifications(List<InAppNotificationDTO> inAppNotificationList) {
        ModelMapper modelMapper = new ModelMapper();
        List<InAppNotification> inAppNotifications = modelMapper.map(inAppNotificationList, new TypeToken<List<InAppNotification>>() {}.getType());
        Long userId = inAppNotificationList.getFirst().getUserId();
        for (InAppNotification notification : inAppNotifications) {
            notification.setCreatedBy(userId);
            notification.setUpdatedBy(userId);
        }
        inappNotificationRepository.saveAll(inAppNotifications);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateInappNotificationStatus(List<Long> notificationIds) {
        List<InAppNotification> inAppNotifications = inappNotificationRepository.findByIdIn(notificationIds);
        inAppNotifications.stream().forEach(notification -> {
            notification.setViewed(Constants.BOOLEAN_TRUE);
        });
        inappNotificationRepository.saveAll(inAppNotifications);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<InAppNotificationDTO> fetchInappNotification(Long userId) {
        List<InAppNotification> inAppNotifications = inappNotificationRepository.findByUserIdAndIsViewed(userId, Constants.BOOLEAN_FALSE);
        ModelMapper modelMapper = new ModelMapper();
        List<InAppNotificationDTO> inAppNotificationDTOS = modelMapper.map(inAppNotifications, new TypeToken<List<InAppNotificationDTO>>() {}.getType());
        return inAppNotificationDTOS;
    }
}
