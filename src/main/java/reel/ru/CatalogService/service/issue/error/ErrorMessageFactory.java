package reel.ru.CatalogService.service.issue.error;

import reel.ru.CatalogService.service.issue.warning.RequestWarning;
import reel.ru.CatalogService.service.issue.warning.WarningReason;

/**
 * The {@code ErrorMessageFactory} is a factory class, that standardized messages for {@link RequestError} message field.
 * @see RequestError
 */
public class ErrorMessageFactory {
    /**
     * @param reason one of a {@link ErrorReason} enum value.
     * @return unformatted {@link String} message for {@link RequestError} or his child classes.
     * @see ErrorReason
     * @see RequestError
     */
    public static String get(ErrorReason reason) {
        return switch(reason) {
            case JSON_FORMAT, BAD_FORMAT -> "Bad data format.";
            case NOT_MATCH -> "Value is not match : %s.";
            case EMPTY -> "%s is empty or null.";
        };
    }
}