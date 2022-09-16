package com.project.telecounselor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.project.telecounselor.message.SuccessCode;
import com.project.telecounselor.message.SuccessResponse;
import com.project.telecounselor.common.logger.TelecounselorLogger;
import com.project.telecounselor.model.dto.EmailDTO;
import com.project.telecounselor.model.entity.EmailTemplate;
import com.project.telecounselor.service.EmailService;

import io.swagger.annotations.Api;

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
@Api(basePath = "/email", value = "master_data", description = "Email related APIs", produces = "application/json")
public class EmailController {

	@Autowired
	private EmailService emailService;

	/**
	 * <p>
	 * Send Email using email dto object.
	 * </p>
	 * 
	 * @param EmailDTO
	 * @return void
	 */
	@RequestMapping(value = "/send-email", method = RequestMethod.POST)
	public SuccessResponse<Boolean> sendEmailNotification(@RequestBody EmailDTO emailDto) {
		return new SuccessResponse(SuccessCode.SEND_EMAIL_USING_SMTP, emailService.sendEmailNotification(emailDto), HttpStatus.OK);
	}

	/**
	 * <p>
	 * Construct and send email using body, subject, to etc construct using below
	 * email dto object
	 * </p>
	 * 
	 * @param EmailDto
	 * @return void
	 */
	@RequestMapping(value = "/send-custom-email", method = RequestMethod.POST)
	public void sendCustomEmail(@RequestBody EmailDTO emailDto) {
		emailService.sendCustomEmail(emailDto.getToMails(), emailDto.getCcMails(), emailDto.getBccMails(),
				emailDto.getBody(), emailDto.getType(), emailDto.getSubject(), emailDto.isHaveAttachment(),
				emailDto.getFileNames(), emailDto.getBodyParseValue(), emailDto.getBodyParseName());
	}

	/**
	 * <p>
	 * Get email template entity based on type.
	 * </p>
	 * 
	 * @param type
	 * @return Email Template Entity
	 */
	@RequestMapping(value = "/email-type/{type}", method = RequestMethod.GET)
	public SuccessResponse<EmailTemplate> getEmailTemplate(@PathVariable(value = "type") String type) {
		return new SuccessResponse<EmailTemplate>(SuccessCode.GET_EMAIL_TEMPLATE_BY_TYPE,
				emailService.getEmailTemplate(type), HttpStatus.OK);
	}
}
