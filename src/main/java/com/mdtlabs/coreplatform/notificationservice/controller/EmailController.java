package com.mdtlabs.coreplatform.notificationservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mdtlabs.coreplatform.common.Constants;
import com.mdtlabs.coreplatform.common.model.dto.EmailDTO;
import com.mdtlabs.coreplatform.common.model.entity.EmailTemplate;
import com.mdtlabs.coreplatform.common.model.entity.OutBoundEmail;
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

	/**
	 * <p>
	 * Send Email using email dto object.
	 * </p>
	 *
	 * @param emailDto - email dto
	 * @return void
	 */
	@PostMapping(value = "/send-email")
	public SuccessResponse<Boolean> sendEmailNotification(@RequestBody EmailDTO emailDto) {
		return new SuccessResponse(SuccessCode.SEND_EMAIL_USING_SMTP, 
				emailService.sendEmailNotification(emailDto), HttpStatus.OK);
	}

	/**
	 * <p>
	 * Get email template entity based on type.
	 * </p>
	 *
	 * @param type - email template type
	 * @return Email Template Entity
	 */
	@GetMapping(value = "/email-type/{type}")
	public ResponseEntity<EmailTemplate> getEmailTemplate(@PathVariable(Constants.TYPE) String type) {		
		return ResponseEntity.ok().body(emailService.getEmailTemplate(type));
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
	public ResponseEntity<Boolean> createOutBoundEmail(@RequestBody OutBoundEmail email) {
		OutBoundEmail outBoundEmail = emailService.createOutBoundEmail(email);
		return ResponseEntity.ok().body(null != outBoundEmail);
	}
}
