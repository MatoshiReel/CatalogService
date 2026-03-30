package reel.ru.CatalogService.mapper.origin;

import org.springframework.stereotype.Component;
import reel.ru.CatalogService.dto.origin.RatingDto;
import reel.ru.CatalogService.entity.Rating;
import reel.ru.CatalogService.mapper.DtoMapper;

@Component
public class RatingDtoMapper implements DtoMapper<RatingDto, Rating> {
    private final ReviewSourceDtoMapper reviewSourceDtoMapper;

    public RatingDtoMapper(ReviewSourceDtoMapper reviewSourceDtoMapper) {
        this.reviewSourceDtoMapper = reviewSourceDtoMapper;
    }

    @Override
    public RatingDto toDto(Rating entity) {
        if(entity == null)
            return  null;
        RatingDto dto = new RatingDto();
        dto.score = entity.getScore();
        dto.votesCount = entity.getVotesCount();
        dto.reviewSource = reviewSourceDtoMapper.toDto(entity.getReviewSource());
        return dto;
    }

    @Override
    public Rating fromDto(RatingDto dto) {
        if(dto == null)
            return  null;
        Rating entity = new Rating();
        entity.setScore(dto.score);
        entity.setVotesCount(dto.votesCount);
        entity.setReviewSource(reviewSourceDtoMapper.fromDto(dto.reviewSource));
        return entity;
    }
}
