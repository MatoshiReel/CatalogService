package reel.ru.CatalogService.service.issue.warning;

/**
 * The {@code WarningMessageFactory} is a factory class, that standardized messages for {@link RequestWarning} message field.
 * @see RequestWarning
 */
public class WarningMessageFactory {
    /**
     * @param reason one of a {@link WarningReason} enum value.
     * @return unformatted {@link String} message for {@link RequestWarning} or his child classes.
     * @see WarningReason
     * @see RequestWarning
     */
    public static String get(WarningReason reason) {
        return switch(reason) {
            case DUPLICATION -> "Request data already has his twin in the body or database, duplicated value : '%s'";
            case EMPTY -> "%s is empty or null.";
        };
    }
}