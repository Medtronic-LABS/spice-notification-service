package com.project.telecounselor.service.impl;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.springframework.http.MediaType;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.project.telecounselor.common.Constants;
import com.project.telecounselor.common.util.CommonUtil;
import com.project.telecounselor.model.dto.EmailDTO;
import com.project.telecounselor.model.entity.EmailTemplate;
import com.project.telecounselor.model.entity.EmailTemplateValue;
import com.project.telecounselor.model.entity.Notification;
import com.project.telecounselor.model.entity.User;
import com.project.telecounselor.repository.EmailTemplateRepository;
import com.project.telecounselor.service.EmailService;
import org.springframework.web.client.RestTemplate;

/**
 * <p>
 * This service class contain all the business logic for email module and
 * perform all the email operation here.
 * </p>
 * 
 * @author VigneshKumar created on July 22, 2022
 */
@Service
public class EmailServiceImpl implements EmailService {

	@Autowired
	private org.springframework.cloud.client.discovery.DiscoveryClient discoveryClient;

	private static final Logger LOGGER = LoggerFactory.getLogger(EmailServiceImpl.class);

	private RestTemplate restService = new RestTemplate();

	@Value("${app.sendgrid-apikey}")
	private String SENDGRID_API_KEY;

	@Value("${app.mail-from}")
	private String MAIL_FROM;

	@Value("${app.mail-host}")
	private String MAIL_HOST;

	@Value("${app.mail-port}")
	private String MAIL_PORT;

	@Value("${app.mail-user}")
	private String MAIL_USER;

	@Value("${app.mail-password}")
	private String MAIL_PASSWORD;

	@Value("${app.url}")
	private String APP_URL;

	@Value("${app.mail-send}")
	private String MAIL_SEND;

	@Autowired
	private EmailTemplateRepository emailTemplateRepository;

	@Override
	public boolean sendEmailUsingStmp(EmailDTO emailDto) {
		LOGGER.info("Sending email: " + emailDto);
		try {
			if (MAIL_SEND.equalsIgnoreCase(Constants.TRUE)) {
				Properties properties = new Properties();
				properties.put("mail.smtp.auth", "true");
				properties.put("mail.smtp.starttls.enable", "true");
				properties.put("mail.smtp.host", "smtp.gmail.com");
				properties.put("mail.smtp.port", "587");
				properties.put("mail.smtp.ssl.trust", "smtp.gmail.com");
				properties.put("mail.smtp.ssl.protocols", "TLSv1.2");

				Authenticator auth = new Authenticator() {
					protected PasswordAuthentication getPasswordAuthentication() {
						return new PasswordAuthentication(MAIL_USER, MAIL_PASSWORD);
					}
				};
				Session session = Session.getInstance(properties, auth);
				MimeMessage mimeMessage = new MimeMessage(session);
				mimeMessage.addHeader("Content-type", "text/HTML; charset=UTF-8");
				mimeMessage.addHeader("format", "flowed");
				mimeMessage.addHeader("Content-Transfer-Encoding", "8bit");
				mimeMessage.setFrom(MAIL_FROM);
				mimeMessage.setReplyTo(InternetAddress.parse(MAIL_FROM, false));
				mimeMessage.setSubject(emailDto.getSubject(), "UTF-8");
				mimeMessage.setContent(emailDto.getBody(), "text/html; charset=utf-8");
				mimeMessage.setSentDate(new Date());
				mimeMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(
						StringUtils.isNotBlank(emailDto.getTo()) ? emailDto.getTo() : Constants.EMPTY, false));
				mimeMessage.setRecipients(Message.RecipientType.CC, InternetAddress
						.parse(StringUtils.isNotBlank(emailDto.getCc()) ? emailDto.getCc() : Constants.EMPTY, false));
				mimeMessage.setRecipients(Message.RecipientType.BCC, InternetAddress
						.parse(StringUtils.isNotBlank(emailDto.getBcc()) ? emailDto.getBcc() : Constants.EMPTY, false));
				if (emailDto.isHaveAttachment()) {
//					addAttachments(emailDto.getFileNames(), mimeMessage);
				}
				Transport.send(mimeMessage);
			}
			return true;
		} catch (Exception e) {
			LOGGER.error("Error while sending email:", e);
			return false;
		}
	}

	@Override
	public EmailTemplate getEmailTemplate(String type) {
		return emailTemplateRepository.getTemplate(type);
	}

	@Override
	public void sendCustomEmail(String toMail, String ccMails, String bccMails, String body, String type,
			String subject, boolean isHaveAttachment, List<String> fileNames, String bodyParseValue,
			String bodyParseName) {
		// TODO Auto-generated method stub

	}

	@Override
	public String createNotificationAndSendEmail(EmailDTO email, String sendStatus) {
		try {
			Notification notification = new Notification(email.getSubject(), email.getBody(), email.getToMails());
			notification.setStatus(Constants.ERROR.equalsIgnoreCase(sendStatus) ? Constants.NOTIFICAION_STATUS_FAILED
					: Constants.NOTIFICAION_STATUS_PROCESSED);
			String emailIp = getNotificationInfo() + "/notification-service/notification";
			HttpHeaders header = new HttpHeaders();
			HttpEntity<Notification> notificationEntity = new HttpEntity<>(notification, header);
			header.setContentType(MediaType.APPLICATION_JSON);
			ResponseEntity<Map> notificationResponse = restService.exchange(emailIp , HttpMethod.POST,
					notificationEntity, Map.class);
			if (null != notificationResponse.getBody().get("entity")) {
				return Constants.SUCCESS;
			} else {
				LOGGER.info("Error while saving notification for email");
				return Constants.ERROR;
			}
		} catch (Exception error) {
			LOGGER.error("Error while sending email : " + error);
			return Constants.ERROR;
		}
	}

	/**
	 * <p>
	 * Get notification ip information
	 * </p>
	 * 
	 * @return String
	 */
	private String getNotificationInfo() {
		String ipInfo = "";
		ServiceInstance instance = null;
		try {
			List<ServiceInstance> instanceList = new ArrayList<>();
			instanceList = discoveryClient.getInstances("NOTIFICATION");
			if (!instanceList.isEmpty()) {
				instance = instanceList.get(0);
			}
			if (null != instance) {
				ipInfo = instance.getUri().toString();

			}
		} catch (Exception e) {
			e.getMessage();
		}
		return ipInfo;
	}

	@Override
	public boolean sendEmailNotification(EmailDTO email) {
		return sendEmailUsingStmp(email);
		/*
		 * notificationService.executeRunnable(new Runnable(){ public void run() { try{
		 * } catch(Exception e) { OlamzeusLogger.logError(e.getMessage()); } } });
		 */
	}
}
