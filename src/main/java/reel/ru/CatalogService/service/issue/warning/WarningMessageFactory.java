package reel.ru.CatalogService.service.issue.warning;

public class WarningMessageFactory {
    public static String get(WarningReason reason) {
        return switch(reason) {
            case DUPLICATION -> "Request data already has his twin in the body or database, duplicated value : '%s'";
            case EMPTY -> "%s is empty or null.";
        };
    }
}
