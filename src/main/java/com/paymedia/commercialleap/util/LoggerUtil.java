package com.paymedia.commercialleap.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LoggerUtil {

    public static void logInfo(String message) {
        log.info(message);
    }

    public static void logWarn(String message) {
        log.warn(message);
    }

    public static void logError(String message, Throwable throwable) {
        log.error(message, throwable);
    }

    public static void logDebug(String message) {
        log.debug(message);
    }
}
