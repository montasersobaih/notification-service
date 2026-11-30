package com.mj.service.notification.service;

import com.mj.service.notification.model.command.AccountActivationCommand;
import com.mj.service.notification.model.response.RenderedTemplate;
import com.mj.spring.boot.core.command.CommandHandler;
import jakarta.mail.MessagingException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 18-11-2026
 * @since 1.0.0
 */

@Service
public final class AccountActivationCommandHandler implements CommandHandler<AccountActivationCommand, RenderedTemplate> {

    private static final Logger log = LoggerFactory.getLogger(AccountActivationCommandHandler.class);

    private final SpringTemplateRenderer springTemplateRenderer;

    private final JavaMailSender mailSender;

    private final String sender;

    private final ResourceBundleMessageSource messageSource;

    @Autowired
    public AccountActivationCommandHandler(
        SpringTemplateRenderer springTemplateRenderer,
        JavaMailSender mailSender,
        @Value("${spring.mail.sender}") String sender,
        ResourceBundleMessageSource messageSource) {
        this.springTemplateRenderer = springTemplateRenderer;
        this.mailSender = mailSender;
        this.sender = sender;
        this.messageSource = messageSource;
    }

    @Override
    public RenderedTemplate handle(AccountActivationCommand account) {
        var appInfo = account.appInfo();
        var recipient = account.recipient();
        var activationData = account.activationData();

        var content = springTemplateRenderer.renderActivationEmail(appInfo, recipient, activationData);

        try {
            var message = mailSender.createMimeMessage();
            var helperMode = MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED;
            var helperCharset = StandardCharsets.UTF_8.name();

            var subjectKey = "message.mail.activation.subject";
            var subject = messageSource.getMessage(subjectKey, null, Locale.getDefault());

            var mimeMessageHelper = new MimeMessageHelper(message, helperMode, helperCharset);
            mimeMessageHelper.setFrom(sender, appInfo.name());
            mimeMessageHelper.setReplyTo(appInfo.supportEmail());
            mimeMessageHelper.setTo(recipient.email());
            mimeMessageHelper.setSubject(subject.formatted(appInfo.name()));
            mimeMessageHelper.setText(content.plainText(), content.html());

            mailSender.send(message);
            log.info("Activation email has been sent to {} address", recipient.name());
        } catch (MessagingException | UnsupportedEncodingException ex) {
            throw new RuntimeException(ex);
        }

        return content;
    }
}
