package com.mdtlabs.coreplatform.notificationservice.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mdtlabs.coreplatform.commonservice.common.Constants;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.SMSTemplate;
import com.mdtlabs.coreplatform.notificationservice.repository.SmsTemplateRepository;
import com.mdtlabs.coreplatform.notificationservice.service.SmsTemplateService;

/**
 * <p>
 * This service class contain all the business logic for notification module and
 * perform all the SMS template operation here.
 * </p>
 *
 * @author VigneshKumar created on July 22, 2022
 */
@Service
public class SmsTemplateServiceImpl implements SmsTemplateService {

	@Autowired
	SmsTemplateRepository smsTemplateRepository;

	@Override
	public SMSTemplate getSmsTemplateValues(String templateType) {
		return smsTemplateRepository.findByType(templateType);
	}

    @Override
    public List<SMSTemplate> getSMSTemplates(List<String> list) {
        return smsTemplateRepository.getSMSTemplates(Constants.TEMPLATE_LIST);
    }

}
