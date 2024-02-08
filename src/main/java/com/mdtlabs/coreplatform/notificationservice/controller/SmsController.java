package com.mdtlabs.coreplatform.notificationservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdtlabs.coreplatform.commonservice.common.model.dto.SmsDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.OutBoundSMS;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.SMSTemplate;
import com.mdtlabs.coreplatform.notificationservice.message.SuccessCode;
import com.mdtlabs.coreplatform.notificationservice.message.SuccessResponse;
import com.mdtlabs.coreplatform.notificationservice.service.SmsService;
import com.mdtlabs.coreplatform.notificationservice.service.SmsTemplateService;

/**
 * <p>
 * SMS Controller used to perform any action related to SMS track like read and
 * write.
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
    
    @Autowired
    private SmsTemplateService smsTemplateService;

    @PostMapping("/save-outboundsms")
    public SuccessResponse<String> saveOutBoundSms(@RequestBody List<SmsDTO> smsDataList) {
        smsService.saveOutBoundSms(smsDataList);
        return new SuccessResponse<>(SuccessCode.NOTIFICATION_SAVE, HttpStatus.OK);

    }

    @GetMapping("/get-sms-template-values/{templateType}")
    public ResponseEntity<SMSTemplate> getSmsTemplateValues(@PathVariable("templateType") String templateType) {
        return ResponseEntity.ok().body(templateService.getSmsTemplateValues(templateType));
    }
    
    /**
     * <p>
     * Gets list of SMS template by type.
     * </p>
     *
     * @param list - list of type
     * @return List - list of sms template
     */
    @PostMapping("/get-sms-template")
    public List<SMSTemplate> getSMSTemplates(@RequestBody List<String> list) {
        return smsTemplateService.getSMSTemplates(list);
    }
    
    
    /**
     * <p>
     * Saves out bound sms values in list.
     * </p>
     *
     * @param outBoundSmsList - list of out bound sms
     * @return List - list of out bound sms
     */
    @PostMapping("/save-outboundsms-values")
    public List<OutBoundSMS> saveOutBoundSmsValues(@RequestBody List<OutBoundSMS> outBoundSmsList) {
        return smsService.updateOutBoundSms(outBoundSmsList);
    }

}
