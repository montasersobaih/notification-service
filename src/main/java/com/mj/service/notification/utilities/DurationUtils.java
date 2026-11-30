package com.mj.service.notification.utilities;

import java.time.Duration;

/**
 * <p><b>Project:</b> notification-service</p>
 *
 * @author Montaser Jamal
 * @email montaser.jjs@proton.me
 * @created 18-11-2026
 * @since 1.0.0
 */

public final class DurationUtils {

    public static String toHumanReadableText(Duration duration) {
        var value = duration.toMinutes();
        if (value < 60) {
            return value + (value == 1 ? " minute" : " minutes");
        }

        value = duration.toHours();
        if (value < 48) {
            return value + (value == 1 ? " hour" : " hours");
        }

        value = duration.toDays();
        return value + (value == 1 ? " day" : " days");
    }
}
