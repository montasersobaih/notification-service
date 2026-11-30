package com.mj.service.notification.exception.handler;

import com.mj.spring.boot.core.exception.handler.web.RestBaseExceptionHandler;
import com.mj.spring.boot.core.response.ApiError;
import com.mj.spring.boot.core.response.ApiResponse;
import java.util.List;
import java.util.regex.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.MailParseException;
import org.springframework.mail.MailSendException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 28-11-2026
 * @since 1.0.0
 */

@Profile("dev")
@RestControllerAdvice
public final class ApiExceptionHandler extends RestBaseExceptionHandler {

    @Autowired
    public ApiExceptionHandler(MessageSource messageSource) {
        super(messageSource);
    }

    @ExceptionHandler(MailParseException.class)
    public ApiResponse<ApiError> handleParse(MailParseException ex) {
        log.error("MailParseException", ex);
        return new ApiResponse<>(new ApiError(
            HttpStatus.BAD_REQUEST,
            "Parsing email addresses failed",
            List.of("Invalid email content or address")
        ));
    }

    @ExceptionHandler(MailSendException.class)
    public ApiResponse<ApiError> handleSend(MailSendException ex) {
        var message = ex.getMessage();

        if (message.contains("Invalid `to` field")) {
            var matcher = Pattern.compile("`[\\w-]+(?:\\.[\\w-]+)+`").matcher(message);
            if (matcher.find()) {
                message = "exception.mail.recipient.invalid-address";
                message = translateMessage(message).formatted(matcher.group(0));
            }
        }

        log.error("Email sending failed", ex);
        return new ApiResponse<>(new ApiError(
            HttpStatus.BAD_REQUEST,
            "Failed to send email",
            List.of(message)
        ));
    }

    @ExceptionHandler(MailAuthenticationException.class)
    public ApiResponse<ApiError> handleAuth(MailAuthenticationException ex) {
        log.error("Mail server authentication failed", ex);
        return new ApiResponse<>(new ApiError(
            HttpStatus.INTERNAL_SERVER_ERROR,
            List.of("Mail server authentication failed")
        ));
    }
}
