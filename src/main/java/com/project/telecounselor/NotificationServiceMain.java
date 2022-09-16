package com.project.telecounselor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.ComponentScan;

import com.project.telecounselor.common.Constants;

/**
 * <p>
 * Notification based operation performed in this service.
 * </p>
 * @author Vigneshkumar created on Jun 30, 2022.
 */
@SpringBootApplication
@ComponentScan(value = Constants.PACKAGE_TELECOUNSELOR)
@EnableEurekaClient
public class NotificationServiceMain {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceMain.class, args);
    }
}
