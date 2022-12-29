package com.mdtlabs.coreplatform.notificationservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mdtlabs.coreplatform.common.model.entity.SMSTemplate;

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
public interface SmsTemplateRepository extends JpaRepository<SMSTemplate, Long> {

	SMSTemplate findByType(String templateType);

}
