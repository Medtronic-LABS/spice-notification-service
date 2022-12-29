package com.mdtlabs.coreplatform.notificationservice.scheduler;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.mdtlabs.coreplatform.common.model.dto.EmailDTO;
import com.mdtlabs.coreplatform.common.model.entity.OutBoundEmail;
import com.mdtlabs.coreplatform.notificationservice.service.EmailService;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

/**
 * This class perform scheduling cron jobs for email.
 * 
 * @author Karthick Murugesan
 */
@EnableScheduling
@Configuration
@ConditionalOnProperty(name = "spring.enable.scheduling.email")
public class EmailScheduler {

	@Autowired
	private EmailService emailService;
	
	@Value("${app.mail-send}")
	private String ENABLE_EMAIL_NOTIFICATION;

	/**
	 * Schedules unprocessed mail based on cron expression.
	 */
	@Scheduled(cron = "${scheduler.cron.email}")
	public void scheduleTaskUsingCronExpression() {
		if (Boolean.parseBoolean(ENABLE_EMAIL_NOTIFICATION)) {
			List<OutBoundEmail> mails = emailService.getOutBoundEmails();
			List<OutBoundEmail> emailsListToUpdate = new ArrayList<>();
			if (!mails.isEmpty()) {
				for (OutBoundEmail outBoundEmail : mails) {
					EmailDTO mail = new EmailDTO(outBoundEmail.getTo(), outBoundEmail.getCc(), outBoundEmail.getBcc(),
							outBoundEmail.getSubject(), outBoundEmail.getBody());
					boolean isSended = emailService.sendEmailNotification(mail);
					if (isSended) {
						outBoundEmail.setProcessed(isSended);
					} else {
						outBoundEmail.setRetryAttempts(outBoundEmail.getRetryAttempts() + 1);
					}
					emailsListToUpdate.add(outBoundEmail);
				}
				emailService.updateOutBoundEmails(emailsListToUpdate);
			}
		}
	}
}
