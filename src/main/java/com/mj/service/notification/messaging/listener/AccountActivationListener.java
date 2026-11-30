package com.mj.service.notification.messaging.listener;

import com.mj.service.notification.configuration.RabbitMQConfiguration;
import com.mj.service.notification.model.command.AccountActivationCommand;
import com.mj.spring.boot.core.command.CommandExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 24-11-2026
 * @since 1.0.0
 */

@Component
public class AccountActivationListener {

    private final Logger log = LoggerFactory.getLogger(AccountActivationListener.class);

    private final CommandExecutor cExecutor;

    public AccountActivationListener(CommandExecutor cExecutor) {
        this.cExecutor = cExecutor;
    }

    @RabbitListener(queues = RabbitMQConfiguration.QUEUE)
    public void handle(@Header(AmqpHeaders.MESSAGE_ID) String messageId,
                       @Payload AccountActivationCommand command) {

        log.info("A new RabbitMQ activation email request has been received, messageId={}", messageId);
        cExecutor.execute(command);
    }
}
