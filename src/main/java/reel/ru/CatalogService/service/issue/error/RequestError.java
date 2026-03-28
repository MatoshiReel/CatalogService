package reel.ru.CatalogService.service.issue.error;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import reel.ru.CatalogService.service.issue.RequestIssue;

@Getter
@SuperBuilder
public class RequestError extends RequestIssue {
    private ErrorReason errorReason;
}
