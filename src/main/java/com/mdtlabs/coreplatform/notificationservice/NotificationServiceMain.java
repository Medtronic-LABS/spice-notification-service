package com.mdtlabs.coreplatform.notificationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.redis.RedisRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
// import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.mdtlabs.coreplatform.commonservice.common.Constants;

import net.javacrumbs.shedlock.spring.annotation.EnableSchedulerLock;

/**
 * <p>
 * Notification based operation performed in this service.
 * </p>
 *
 * @author Vigneshkumar created on Jun 30, 2022.
 */
@SpringBootApplication(exclude = { UserDetailsServiceAutoConfiguration.class,
        RedisRepositoriesAutoConfiguration.class })
@ComponentScan(value = Constants.PACKAGE_CORE_PLATFORM)
// @EnableEurekaClient
@EnableScheduling
@EnableFeignClients
@EnableSchedulerLock(defaultLockAtMostFor = "${app.shedlock.sms.start}")
public class NotificationServiceMain {

	/**
	 * This is the main method where the execution starts.
	 *
	 * @param args - argument array to be passed
	 */
	public static void main(String[] args) {
		SpringApplication.run(NotificationServiceMain.class, args);
	}
}
