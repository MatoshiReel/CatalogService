package reel.ru.CatalogService.service.issue.error;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class ParamRequestError extends RequestError {
    private String param;
}
