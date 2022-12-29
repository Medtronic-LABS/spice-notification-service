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

import com.mdtlabs.coreplatform.common.model.entity.OutBoundSMS;
import com.mdtlabs.coreplatform.notificationservice.service.SmsService;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

/**
 * This class performs scheduling cron jobs for sms.
 * 
 * @author Karthick Murugesan
 */
@EnableScheduling
@Configuration
@ConditionalOnProperty(name = "spring.enable.scheduling.sms")
public class SmsScheduler {

	@Autowired
	private SmsService smsService;

	@Value("${app.twilio-account-sid}")
	private String TWILIO_ACCOUNT_SID;

	@Value("${app.twilio-auth-token}")
	private String TWILIO_AUTH_TOKEN;

	@Value("${app.twilio-from-phoneno}")
	private String TWILIO_FROM_PHONENO;

	@Value("${app.cron-time-pattern}")
	private String CRON_TIME_PATTERN;

	@Value("${app.enable-sms-notification}")
	private String ENABLE_SMS_NOTIFICATION;

	/**
	 * Schedules unprocessed sms based on cron expression.
	 */
	@Scheduled(cron = "${scheduler.cron.sms}")
	public void scheduleTaskUsingCronExpression() {
		if (Boolean.parseBoolean(ENABLE_SMS_NOTIFICATION)) {
			List<OutBoundSMS> smsList = smsService.getOutBoundSms();
			List<OutBoundSMS> smsListToUpdate = new ArrayList<>();
			if (!smsList.isEmpty()) {
				Twilio.init(TWILIO_ACCOUNT_SID, TWILIO_AUTH_TOKEN);
				for (OutBoundSMS outBoundSms : smsList) {
					Message message = Message.creator(new PhoneNumber(outBoundSms.getPhoneNumber()),
							new PhoneNumber(TWILIO_FROM_PHONENO), outBoundSms.getBody()).create();
					if (!Objects.isNull(message.getSid())) {
						outBoundSms.setProcessed(true);
					} else {
						outBoundSms.setRetryAttempts(outBoundSms.getRetryAttempts() + 1);
					}
					smsListToUpdate.add(outBoundSms);
				}
				smsService.updateOutBoundSms(smsListToUpdate);

			}
		}

	}
}
