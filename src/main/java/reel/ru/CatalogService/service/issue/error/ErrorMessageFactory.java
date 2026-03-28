package reel.ru.CatalogService.service.issue.error;

public class ErrorMessageFactory {
    public static String get(ErrorReason reason) {
        return switch(reason) {
            case JSON_FORMAT, BAD_FORMAT -> "Bad data format.";
            case NOT_MATCH -> "Value is not match : %s.";
            case EMPTY -> "%s is empty or null.";
        };
    }
}
