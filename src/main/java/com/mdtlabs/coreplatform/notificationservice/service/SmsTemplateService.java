package com.mdtlabs.coreplatform.notificationservice.service;

import com.mdtlabs.coreplatform.commonservice.common.model.entity.SMSTemplate;

/**
 * <p>
 * SmsTemplateService is an interface for a service that deals with SMS templates.
 * </p>
 *
 * @author Prabhu Created on Mar 23, 2023
 */
public interface SmsTemplateService {

    /**
     * <p>
     * This method is used to get an SMSTemplate by its type.
     * </p>
     *
     * @param templateType {@link String} The type of SMS template that needs to be found is given
     * @return {@link SMSTemplate} The SMSTemplate for the given template type is returned
     */
    SMSTemplate getSmsTemplateValues(String templateType);

}
