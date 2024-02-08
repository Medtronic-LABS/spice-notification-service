package com.mdtlabs.coreplatform.notificationservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mdtlabs.coreplatform.commonservice.common.model.entity.SMSTemplate;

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

    public static final String GET_SMS_TEMPLATE = "FROM SMSTemplate as st WHERE st.type in (:list)";

    /**
     * <p>
     * Gets list of SMS template.
     * </p>
     *
     * @param list - list of values
     * @return List - list of SMS template
     */
    @Query(value = GET_SMS_TEMPLATE)
    public List<SMSTemplate> getSMSTemplates(List<String> list);
    
    SMSTemplate findByType(String templateType);

}
