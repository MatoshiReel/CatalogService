package reel.ru.CatalogService.mapper.origin;

import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.ReviewSourceDto;
import reel.ru.CatalogService.entity.ReviewSource;
import reel.ru.CatalogService.mapper.DtoMapper;

@Component
public class ReviewSourceDtoMapper implements DtoMapper<ReviewSourceDto, ReviewSource> {
    @Override
    public ReviewSourceDto toDto(ReviewSource entity) {
        ReviewSourceDto dto = new ReviewSourceDto();
        dto.title = entity.getTitle();
        dto.name = entity.getName();
        return dto;
    }

    @Override
    public ReviewSource fromDto(ReviewSourceDto dto) {
        ReviewSource entity = new ReviewSource();
        entity.setTitle(dto.title);
        entity.setName(dto.name);
        return entity;
    }
}
