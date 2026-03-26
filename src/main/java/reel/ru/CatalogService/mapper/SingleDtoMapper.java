package reel.ru.CatalogService.mapper;

public interface SingleDtoMapper<D, E> {
    E fromDto(D dto);
}
