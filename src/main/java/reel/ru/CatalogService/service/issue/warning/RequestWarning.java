package reel.ru.CatalogService.service.issue.warning;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import reel.ru.CatalogService.service.issue.RequestIssue;

@Getter
@SuperBuilder
public class RequestWarning extends RequestIssue {
    private WarningReason warningReason;
}
