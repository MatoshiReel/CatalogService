package reel.ru.CatalogService.service.issue;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public abstract class RequestIssue {
    protected String message;
}
