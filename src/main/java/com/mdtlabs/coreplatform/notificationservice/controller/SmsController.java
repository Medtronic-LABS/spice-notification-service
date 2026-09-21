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

import com.mdtlabs.coreplatform.commonservice.common.model.dto.SmsDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.SMSTemplate;
import com.mdtlabs.coreplatform.notificationservice.service.SmsService;
import com.mdtlabs.coreplatform.notificationservice.service.SmsTemplateService;

/**
 * <p>
 * SMS Controller class that defines REST API endpoints for managing SMS templates and outbound SMS messages.
 * </p>
 *
 * @author Prabu created on 23 Mar 2023
 */
@RestController
@RequestMapping(value = "/sms")
public class SmsController {

    @Autowired
    SmsService smsService;

    @Autowired
    SmsTemplateService templateService;

    /**
     * <p>
     * Saves a list of outbound SMS messages.
     * This method takes a list of SmsDTO objects, each representing an outbound SMS message, and saves them using the SmsService.
     * After the save operation, it returns a SuccessResponse with a success code and HTTP status.
     * </p>
     *
     * @param smsDataList The list of SmsDTO objects representing the outbound SMS messages to be saved.
     * @return A SuccessResponse indicating the success of the save operation, a success code, and an HTTP status.
     */
    @PostMapping("/save-outboundsms")
    public boolean saveOutBoundSms(@RequestBody List<SmsDTO> smsDataList) {
        return smsService.saveOutBoundSms(smsDataList);
    }

    /**
     * <p>
     * Retrieves the values of an SMS template by its type.
     * This method calls the getSmsTemplateValues method of the SmsTemplateService to fetch the SMS template values.
     * The fetched values are wrapped in a ResponseEntity object.
     * </p>
     *
     * @param templateType The type of the SMS template to fetch its values.
     * @return A ResponseEntity containing the fetched SMS template values.
     */
    @GetMapping("/get-sms-template-values/{templateType}")
    public ResponseEntity<SMSTemplate> getSmsTemplateValues(@PathVariable("templateType") String templateType) {
        return ResponseEntity.ok().body(templateService.getSmsTemplateValues(templateType));
    }

}
