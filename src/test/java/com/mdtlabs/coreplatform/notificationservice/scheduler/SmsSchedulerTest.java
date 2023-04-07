package com.mdtlabs.coreplatform.notificationservice.scheduler;

import java.util.List;

import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.test.util.ReflectionTestUtils;

import com.amazonaws.services.sns.AmazonSNS;
import com.mdtlabs.coreplatform.notificationservice.service.SmsService;


@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class SmsSchedulerTest {

    @InjectMocks
    SmsScheduler smsScheduler;

    @Mock
    SmsService smsService;

    @Test
    void sendEmailUsingSmtp() {
        ReflectionTestUtils.setField(smsScheduler, "ENABLE_SMS_NOTIFICATION_TWILIO", "true");
        when(smsService.getOutBoundSms()).thenReturn(List.of());
        smsScheduler.scheduleTaskUsingCronExpression();
        verify(smsService, atLeastOnce()).getOutBoundSms();
    }

    @Test
    void sendEmailUsingSmtpFalse() {
        ReflectionTestUtils.setField(smsScheduler, "ENABLE_SMS_NOTIFICATION_TWILIO", "false");
        when(smsService.getOutBoundSms()).thenReturn(List.of());
        smsScheduler.scheduleTaskUsingCronExpression();
        verify(smsService, times(0)).getOutBoundSms();
    }

    @Test
    void sendSmsTest() {
        ReflectionTestUtils.setField(smsScheduler, "ENABLE_SMS_NOTIFICATION_SNS", "true");
        when(smsService.getOutBoundSms()).thenReturn(List.of());
        smsScheduler.sendSMS();
        verify(smsService, times(1)).getOutBoundSms();
    }

    @Test
    void sendSmsTestFalse() {
        ReflectionTestUtils.setField(smsScheduler, "ENABLE_SMS_NOTIFICATION_TWILIO", "false");
        when(smsService.getOutBoundSms()).thenReturn(List.of());
        smsScheduler.sendSMS();
        verify(smsService, times(0)).getOutBoundSms();
    }

}
