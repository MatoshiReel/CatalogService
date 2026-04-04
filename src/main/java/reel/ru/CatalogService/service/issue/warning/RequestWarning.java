package reel.ru.CatalogService.service.issue.warning;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import reel.ru.CatalogService.service.issue.RequestIssue;
import reel.ru.CatalogService.service.issue.error.ErrorReason;

/**
 * The {@code RequestWarning} is a DTO class, that describes a reason of warning for 2xx response status.
 * @see WarningReason
 */
@Getter
@SuperBuilder
public class RequestWarning extends RequestIssue {
    private WarningReason warningReason;
}