package reel.ru.CatalogService.service.issue.error;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import reel.ru.CatalogService.service.issue.RequestIssue;

/**
 * The {@code RequestError} is a DTO class, that describes a reason of error for 4xx response status.
 * @see ErrorReason
 */
@Getter
@SuperBuilder
public class RequestError extends RequestIssue {
    private ErrorReason errorReason;
}