package reel.ru.CatalogService.mapper;

public interface DtoMapper<D, E> extends SingleDtoMapper<D, E> {
    D toDto(E entity);
}
