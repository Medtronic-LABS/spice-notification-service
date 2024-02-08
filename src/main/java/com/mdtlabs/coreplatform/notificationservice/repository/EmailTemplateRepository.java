package com.mdtlabs.coreplatform.notificationservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mdtlabs.coreplatform.commonservice.common.Constants;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.EmailTemplate;


/**
 * <p>
 * This is the repository class for communicate link between server side and
 * database. This class used to perform all the email template module action in
 * database. In query annotation (nativeQuery = true) the below query perform
 * like SQL. Otherwise its perform like HQL default value for nativeQuery FALSE
 * </p>
 *
 * @author VigneshKumar created on Oct 16, 2020
 *
 */
@Repository
public interface EmailTemplateRepository
	extends JpaRepository<EmailTemplate, Long>, PagingAndSortingRepository<EmailTemplate, Long> {

	public static final String GET_TEMPLATE_BY_TYPE = "select emailTemplate from EmailTemplate "
		+ "as emailTemplate where emailTemplate.type = :type and emailTemplate.appType = :appType";

	/**
	 * <p>
	 * Get template value by type.
	 * </p>
	 *
	 * @param type - template type
	 * @param appType - template application type
	 * @return Email Template Entity
	 */
	@Query(value = GET_TEMPLATE_BY_TYPE)
	public EmailTemplate getTemplate(@Param(Constants.TYPE) String type, @Param(Constants.APP_TYPE) String appType);

}
