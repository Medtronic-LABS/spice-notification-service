package com.project.telecounselor.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.project.telecounselor.common.Constants;
import com.project.telecounselor.model.entity.Notification;

/**
 * <p>
 * This is the repository class for communicate link between server side and
 * database. This class used to perform all the notification related action in
 * database. In query annotation (nativeQuery = true) the below query perform
 * like SQL. Otherwise its perform like HQL default value for nativeQuery FALSE
 * </p>
 * 
 * @author VigneshKumar created on Oct 16, 2020
 *
 */
@Repository
public interface NotificationRepository
		extends JpaRepository<Notification, Long>, PagingAndSortingRepository<Notification, Long> {

	public static final String GET_ALL_NOTIFICATION = "select notification from Notification as notification";
	public static final String UPDATE_NOTIFICATION_STATUS_BY_ID = "update Notification as notification set notification.status = 'Canceled' where notification.id =:notificationId";
	public static final String GET_NOTIFICATION_BY_ID = "select notification from Notification as notification where notification.id =:notificationId ";
	public static final String UPDATE_IS_READ_NOTIFICATION_VALUE = "update Notification as notification set notification.is_read = :status where notification.id =:notificationId";
	// In this following query we use map to return the Vaues in the map(Key,value)
	// format
	public static final String GET_NOTIFICATION_MESSAGES_BY_EMAIL = "select notification.id as id, notification.subject as subject, notification.message as message, DATE_FORMAT(notification.created_at, '%Y-%m-%d') as time "
			+ "from notification as notification where notification.to_email like %:toEmail% order by notification.created_at desc limit "
			+ Constants.WEB_NOTIFICATION_LIMIT;

	/**
	 * <p>
	 * This method get all the active notification details from the database.
	 * </p>
	 * 
	 * @return List of Notification Entity
	 */
	@Query(value = GET_ALL_NOTIFICATION)
	public List<Notification> getAllNotification();

	/**
	 * <p>
	 * This method used to active or inactive the notification using id (0 as
	 * inactive and 1 as active).
	 * </p>
	 * 
	 * @param status
	 * @param notificationId
	 * @return Notification Entity
	 */
	@Modifying
	@Transactional
	@Query(value = UPDATE_NOTIFICATION_STATUS_BY_ID)
	public int updateNotificationStatusById(@Param("notificationId") long notificationId);

	/**
	 * <p>
	 * This method used to get the notification detail using id.
	 * </p>
	 * 
	 * @param notificationId
	 * @return Notification Entity
	 */
	@Query(value = GET_NOTIFICATION_BY_ID)
	public Notification getNotificationById(@Param("notificationId") long notificationId);

}