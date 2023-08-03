package com.mdtlabs.coreplatform.notificationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.redis.RedisRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
// import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.mdtlabs.coreplatform.common.Constants;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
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
@OpenAPIDefinition(servers = {@Server(url = "${app.swagger-server-url}")}, 
    info = @Info(title = "Admin API", version = Constants.VERSION, description = Constants.DOCUMENTATION_USER_API))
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
