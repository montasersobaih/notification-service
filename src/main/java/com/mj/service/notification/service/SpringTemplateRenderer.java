package com.mj.service.notification.service;

import com.mj.service.notification.model.ActivationData;
import com.mj.service.notification.model.AppInfo;
import com.mj.service.notification.model.Recipient;
import com.mj.service.notification.model.response.RenderedTemplate;
import com.mj.service.notification.utilities.DurationUtils;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Year;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 20-11-2026
 * @since 1.0.0
 */

@Component
public class SpringTemplateRenderer {

    private final SpringTemplateEngine htmlTemplateEngine;

    private final SpringTemplateEngine textTemplateEngine;

    @Autowired
    public SpringTemplateRenderer(MessageSource messageSource) {
        this.htmlTemplateEngine = buildEngine(".html", TemplateMode.HTML, messageSource);
        this.textTemplateEngine = buildEngine(".txt", TemplateMode.TEXT, messageSource);
    }

    public RenderedTemplate renderActivationEmail(AppInfo appInfo, Recipient recipient, ActivationData activationData) {
        var durationOfSeconds = Duration.ofSeconds(activationData.expirationTime());

        var context = new Context();

        context.setVariable("appCharacterLogo", Character.toUpperCase(appInfo.name().charAt(0)));
        context.setVariable("appName", appInfo.name());
        context.setVariable("logoUrl", appInfo.logoUrl());
        context.setVariable("recipientName", recipient.name());
        context.setVariable("activationUrl", activationData.activationLink());
        context.setVariable("expirationTime", DurationUtils.toHumanReadableText(durationOfSeconds));
        context.setVariable("supportEmail", appInfo.supportEmail());
        context.setVariable("year", Year.now());

        var html = htmlTemplateEngine.process("email/activation", context);
        var plainText = textTemplateEngine.process("email/activation", context);

        return new RenderedTemplate(html, plainText);
    }

    private static SpringTemplateEngine buildEngine(
        String suffix, TemplateMode templateMode, MessageSource messageSource) {
        var resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(suffix);
        resolver.setTemplateMode(templateMode);
        resolver.setCharacterEncoding(StandardCharsets.UTF_8.name());
        resolver.setCacheable(false);

        return new SpringTemplateEngine() {{
            setTemplateResolver(resolver);
            setMessageSource(messageSource);
        }};
    }
}
