package com.mdtlabs.coreplatform.notificationservice.service;


import java.util.List;

import com.mdtlabs.coreplatform.common.model.entity.SMSTemplate;

/**
 * <p>
 * This an interface class for SMS template service you can implemented this class in any
 * class.
 * </p>
 *
 * @author Jeyaharini T A
 */
public interface SmsTemplateService {

	SMSTemplate getSmsTemplateValues(String templateType);

	/**
     * <p>
     * Gets list of SMS template by type.
     * </p>
     *
     * @param list - list of type
     * @return List - list of sms template
     */
    List<SMSTemplate> getSMSTemplates(List<String> list);

}
