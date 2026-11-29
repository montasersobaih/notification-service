package com.mj.service.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 18-11-2026
 * @since 1.0.0
 */

@SpringBootApplication
@ConfigurationPropertiesScan
public class NotificationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
    }
}
