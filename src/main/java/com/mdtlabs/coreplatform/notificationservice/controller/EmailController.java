package com.mdtlabs.coreplatform.notificationservice.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdtlabs.coreplatform.commonservice.common.Constants;
import com.mdtlabs.coreplatform.commonservice.common.model.dto.EmailDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.dto.OutBoundEmailDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.EmailTemplate;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.OutBoundEmail;
import com.mdtlabs.coreplatform.notificationservice.message.SuccessCode;
import com.mdtlabs.coreplatform.notificationservice.message.SuccessResponse;
import com.mdtlabs.coreplatform.notificationservice.service.EmailService;

/**
 * <p>
 * Email Controller used to perform any action related to Email services track
 * like read and write.
 * </p>
 *
 * @author VigneshKumar created on 22 July 2022
 * 
 */
@RestController
@RequestMapping(value = "/email")
public class EmailController {

	@Autowired
	private EmailService emailService;
	
	private ModelMapper modelMapper = new ModelMapper();

	/**
	 * <p>
	 * Send Email using email dto object.
	 * </p>
	 *
	 * @param emailDto - email dto
	 * @return Boolean - success response
	 */
	@PostMapping(value = "/send-email")
	public SuccessResponse<Boolean> sendEmailNotification(@RequestBody EmailDTO emailDto) {
		return new SuccessResponse<>(SuccessCode.SEND_EMAIL_USING_SMTP,
				emailService.sendEmailNotification(emailDto), HttpStatus.OK);
	}

	/**
	 * <p>
	 * Get email template entity based on type.
	 * </p>
	 *
	 * @param type - email template type
	 * @param appType - application type.
	 * @return Email Template Entity
	 */
	@GetMapping(value = "/email-type/{type}/{appType}")
	public ResponseEntity<EmailTemplate> getEmailTemplate(@PathVariable(Constants.TYPE) String type,
			@PathVariable(Constants.APP_TYPE) String appType) {
		return ResponseEntity.ok().body(emailService.getEmailTemplate(type, appType));
	}

	/**
	 * <p>
	 * Creates a outboundemail entity .
	 * </p>
	 *
	 * @param email - out bound email
	 * @return Email Template Entity
	 */
	@PostMapping(value = "/create")
    public ResponseEntity<Boolean> createOutBoundEmail(@RequestBody OutBoundEmailDTO emailDto) {
        OutBoundEmail outBoundEmail = emailService.createOutBoundEmail(modelMapper.map(emailDto, OutBoundEmail.class));
        return ResponseEntity.ok().body(null != outBoundEmail);
    }

	@GetMapping("/health-check")
	public SuccessResponse<Boolean> healthCheck() {
		return new SuccessResponse<>(SuccessCode.HEALTH_CHEACK,
				Boolean.TRUE, HttpStatus.OK);
	}
	
}
