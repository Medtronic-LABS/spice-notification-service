package com.mdtlabs.coreplatform.notificationservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mdtlabs.coreplatform.commonservice.common.model.entity.OutBoundEmail;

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
public interface OutBoundEmailRepository extends JpaRepository<OutBoundEmail, Long> {

	public static final String GET_OUTBOUND_MAILS = "select mail from OutBoundEmail as mail"
		+ " where mail.isProcessed=false and mail.retryAttempts < :emailRetryAttempts";

	@Query(value = GET_OUTBOUND_MAILS)
	public List<OutBoundEmail> getAllMail(@Param("emailRetryAttempts") int emailRetryAttempts);

}
