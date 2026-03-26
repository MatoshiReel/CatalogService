package reel.ru.CatalogService.mapper.origin;

import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.CountryDto;
import reel.ru.CatalogService.entity.Country;
import reel.ru.CatalogService.mapper.DtoMapper;

@Component
public class CountryDtoMapper implements DtoMapper<CountryDto, Country> {
    @Override
    public CountryDto toDto(Country entity) {
        CountryDto dto = new CountryDto();
        dto.name = entity.getName();
        return dto;
    }

    @Override
    public Country fromDto(CountryDto dto) {
        Country entity = new Country();
        entity.setName(dto.name);
        return entity;
    }
}
