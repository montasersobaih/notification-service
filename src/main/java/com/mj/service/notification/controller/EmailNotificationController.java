package com.mj.service.notification.controller;

import com.mj.service.notification.configuration.OpenApiConfiguration;
import com.mj.service.notification.model.command.AccountActivationCommand;
import com.mj.spring.boot.core.command.CommandExecutor;
import com.mj.spring.boot.core.response.ApiResponse;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 22-11-2026
 * @since 1.0.0
 */

@ConditionalOnBean(OpenApiConfiguration.class)
@ResponseStatus(HttpStatus.OK)
@RestController
@RequestMapping(value = "/notifications")
public final class EmailNotificationController {

    private final CommandExecutor cExecutor;

    public EmailNotificationController(CommandExecutor cExecutor) {
        this.cExecutor = cExecutor;
    }

    @PostMapping("/activation/email")
    ApiResponse<Void> accountActivationEmail(@RequestBody AccountActivationCommand command) {
        var parsedTemplate = cExecutor.execute(command);
        return new ApiResponse<>((Void) null);
    }
}
