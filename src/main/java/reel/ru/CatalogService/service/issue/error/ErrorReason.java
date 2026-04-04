package reel.ru.CatalogService.service.issue.error;

/**
 * The {@code ErrorReason} is an enum, that points on one of the reason of error for 4xx response status.
 */
public enum ErrorReason {
    JSON_FORMAT,
    BAD_FORMAT,
    NOT_MATCH,
    EMPTY
}