package com.mj.service.notification.configuration;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.ExchangeBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.json.JsonMapper;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 24-11-2026
 * @since 1.0.0
 */

@Configuration
@EnableRabbit
public class RabbitMQConfiguration {

    public static final String QUEUE = "notification.account.activation.email.v1";

    public static final String DLX = "notification.dlx";

    public static final String DLQ = QUEUE + ".dlq";

    @Bean
    Queue accountActivationByEmailQueue() {
        return QueueBuilder
            .durable(QUEUE)
            .deadLetterExchange(DLX)
            .deadLetterRoutingKey(DLQ)
            .build();
    }

    @Bean
    Declarables deadLetterInfrastructure() {
        DirectExchange dlx = ExchangeBuilder
            .directExchange(DLX)
            .durable(true)
            .build();

        Queue dlq = QueueBuilder
            .durable(DLQ)
            .build();

        Binding binding = BindingBuilder
            .bind(dlq)
            .to(dlx)
            .with(DLQ);

        return new Declarables(dlx, dlq, binding);
    }

    @Bean
    MessageConverter jsonMessageConverter(JsonMapper jsonMapper) {
        return new JacksonJsonMessageConverter(jsonMapper);
    }
}
