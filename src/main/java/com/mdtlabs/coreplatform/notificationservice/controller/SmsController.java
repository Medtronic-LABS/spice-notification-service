package com.mdtlabs.coreplatform.notificationservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdtlabs.coreplatform.common.model.dto.SmsDTO;
import com.mdtlabs.coreplatform.common.model.entity.SMSTemplate;
import com.mdtlabs.coreplatform.notificationservice.service.SmsService;
import com.mdtlabs.coreplatform.notificationservice.service.SmsTemplateService;

/**
 * <p>
 * SMS Controller used to perform any action related to
 * SMS track like read and write.
 * </p>
 *
 * @author Vigneshkumar created on 22 July 2022
 *
 */
@RestController
@RequestMapping(value = "/sms")
public class SmsController {

	@Autowired
	SmsService smsService;

	@Autowired
	SmsTemplateService templateService;

	@PostMapping("/save-outboundsms")
	public ResponseEntity<Boolean> saveOutBoundSms(@RequestBody List<SmsDTO> smsDataList) {
		return ResponseEntity.ok().body(smsService.saveOutBoundSms(smsDataList));

	}

	@GetMapping("/get-sms-template-values/{templateType}")
	public ResponseEntity<SMSTemplate> getSmsTemplateValues(@PathVariable("templateType") String templateType) {
		return ResponseEntity.ok().body(templateService.getSmsTemplateValues(templateType));

	}

}
