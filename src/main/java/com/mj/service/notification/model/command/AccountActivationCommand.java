package com.mj.service.notification.model.command;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mj.service.notification.model.response.RenderedTemplate;
import com.mj.service.notification.model.ActivationData;
import com.mj.service.notification.model.AppInfo;
import com.mj.service.notification.model.Recipient;
import com.mj.spring.boot.core.command.Command;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 18-11-2026
 * @since 1.0.0
 */

public record AccountActivationCommand(
        String locale,
        AppInfo appInfo,
        Recipient recipient,
        ActivationData activationData
) implements Command<RenderedTemplate> {}
