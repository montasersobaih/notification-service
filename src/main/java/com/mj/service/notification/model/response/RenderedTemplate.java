package com.mj.service.notification.model.response;

/**
 * Rendered email ready to be handed to the mail sender.
 */

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 21-11-2026
 * @since 1.0.0
 */

public record RenderedTemplate(String html, String plainText) {}
