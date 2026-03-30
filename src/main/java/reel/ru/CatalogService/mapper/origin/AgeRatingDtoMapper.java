package reel.ru.CatalogService.mapper.origin;

import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.AgeRatingDto;
import reel.ru.CatalogService.entity.AgeRating;
import reel.ru.CatalogService.mapper.DtoMapper;

@Component
public class AgeRatingDtoMapper implements DtoMapper<AgeRatingDto, AgeRating> {
    @Override
    public AgeRatingDto toDto(AgeRating entity) {
        if(entity == null)
            return  null;
        AgeRatingDto dto = new AgeRatingDto();
        dto.age = entity.getAge();
        return dto;
    }

    @Override
    public AgeRating fromDto(AgeRatingDto dto) {
        if(dto == null)
            return  null;
        AgeRating entity = new AgeRating();
        entity.setAge(dto.age);
        return entity;
    }
}
