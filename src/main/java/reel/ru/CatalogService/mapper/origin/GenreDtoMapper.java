package reel.ru.CatalogService.mapper.origin;

import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.GenreDto;
import reel.ru.CatalogService.entity.Genre;
import reel.ru.CatalogService.mapper.DtoMapper;

@Component
public class GenreDtoMapper implements DtoMapper<GenreDto, Genre> {
    @Override
    public GenreDto toDto(Genre entity) {
        GenreDto dto = new GenreDto();
        dto.name = entity.getName();
        return dto;
    }

    @Override
    public Genre fromDto(GenreDto dto) {
        Genre entity = new Genre();
        entity.setName(dto.name);
        return entity;
    }
}
