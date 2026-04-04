package reel.ru.CatalogService.service.issue.error;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import reel.ru.CatalogService.service.issue.RequestIssue;

/**
 * @see RequestError
 */
@Getter
@SuperBuilder
public class ParamRequestError extends RequestError {
    private String param;
}