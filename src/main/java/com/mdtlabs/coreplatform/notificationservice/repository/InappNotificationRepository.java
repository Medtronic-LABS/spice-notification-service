package com.mdtlabs.coreplatform.notificationservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mdtlabs.coreplatform.commonservice.common.model.entity.InAppNotification;

/**
 * This is the repository which acts as link between server side and database.
 * This class is used to perform all the complaints module action in database.
 * In query annotation (nativeQuery = true), the below query perform like SQL.
 * Otherwise it performs like HQL.
 *
 * @since Mar 10, 2025
 * @author Dhanalakshmi Muniyan
 */
@Repository
public interface InappNotificationRepository extends JpaRepository<InAppNotification, Long> {

    /**
     * Fetch CBSurveillance records where peerSupervisorId matches the given id and isViewed is false.
     *
     * @param userId the ID of the peer supervisor
     * @param isViewed filter based on isviewed option
     * @return List of CBSurveillance entities
     */
    List<InAppNotification> findByUserIdAndIsViewed(Long userId, Boolean isViewed);

    /**
     * <p>
     * This method is used to retrieve a list of inappNotification from the database based on the provided list of IDs.
     * </p>
     *
     * @param notificationIds The list of IDs for which roles need to be retrieved.
     * @return List<InAppNotification> A list of InAppNotification that match the given IDs.
     */
    List<InAppNotification> findByIdIn(List<Long> notificationIds);
}
