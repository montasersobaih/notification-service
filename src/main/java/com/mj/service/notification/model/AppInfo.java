package com.mj.service.notification.model;

import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.deser.jdk.StringDeserializer;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 18-11-2026
 * @since 1.0.0
 */

interface AppInfoDeserialization {

    @JsonDeserialize(using = StringDeserializer.class)
    String name();

    @JsonDeserialize(using = StringDeserializer.class)
    String logoUrl();
}

public record AppInfo(
    String id,
    String name,
    String logoUrl,
    String website,
    String pushEmail,
    String supportEmail
) implements AppInfoDeserialization {}
