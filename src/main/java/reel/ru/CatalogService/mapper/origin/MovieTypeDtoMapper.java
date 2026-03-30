package reel.ru.CatalogService.mapper.origin;

import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.MovieTypeDto;
import reel.ru.CatalogService.entity.MovieType;
import reel.ru.CatalogService.mapper.DtoMapper;

@Component
public class MovieTypeDtoMapper implements DtoMapper<MovieTypeDto, MovieType> {
    @Override
    public MovieTypeDto toDto(MovieType entity) {
        if(entity == null)
            return  null;
        MovieTypeDto dto = new MovieTypeDto();
        dto.name = entity.getName();
        return dto;
    }

    @Override
    public MovieType fromDto(MovieTypeDto dto) {
        if(dto == null)
            return  null;
        MovieType entity = new MovieType();
        entity.setName(dto.name);
        return entity;
    }
}
