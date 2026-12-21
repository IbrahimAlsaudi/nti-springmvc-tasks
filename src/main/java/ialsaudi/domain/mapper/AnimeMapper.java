package ialsaudi.domain.mapper;

import ialsaudi.domain.dto.*;
import ialsaudi.model.Anime;
import jakarta.validation.Valid;
import org.springframework.stereotype.Component;

@Component
public class AnimeMapper {

    public AnimeDto toDto(Anime anime) {
        return new AnimeDto(
                anime.getId(),
                anime.getTitle(),
                anime.getGenre(),
                anime.getReleaseYear(),
                anime.getEpisodes(),
                anime.getRating()
        );
    }

    public AnimeDto toDto(CreateAnimeRequestDto requestDto) {
        return new AnimeDto(
                null,
                requestDto.title(),
                requestDto.genre(),
                requestDto.releaseYear(),
                requestDto.episodes(),
                requestDto.rating()
        );
    }

    public Anime toEntity(AnimeDto dto) {
        return new Anime(
                dto.id(),
                dto.title(),
                dto.genre(),
                dto.releaseYear(),
                dto.episodes(),
                dto.rating()
        );
    }

    public CreateAnimeResponseDto toCreateAnimeResponseDto(AnimeDto animeDto) {
        return new CreateAnimeResponseDto(
                animeDto.id(),
                animeDto.title(),
                animeDto.genre(),
                animeDto.releaseYear(),
                animeDto.episodes(),
                animeDto.rating()
        );
    }


    public AnimeDto toDto(Long id, @Valid UpdateAnimeRequestDto requestDto) {
        return new AnimeDto(
                id,
                requestDto.title(),
                requestDto.genre(),
                requestDto.releaseYear(),
                requestDto.episodes(),
                requestDto.rating()
        );
    }

    public UpdateAnimeResponseDto toUpdateAnimeResponseDto(AnimeDto animeDto) {
        return new UpdateAnimeResponseDto(
                animeDto.id(),
                animeDto.title(),
                animeDto.genre(),
                animeDto.releaseYear(),
                animeDto.episodes(),
                animeDto.rating()
        );
    }

    public GetAnimeResponseDto toGetAnimeResponseDto(Anime anime) {
        return new GetAnimeResponseDto(
                anime.getId(),
                anime.getTitle(),
                anime.getGenre(),
                anime.getReleaseYear(),
                anime.getEpisodes(),
                anime.getRating()
        );
    }

    public GetAnimeResponseDto toGetAnimeResponseDto(AnimeDto animeDto) {
        return new GetAnimeResponseDto(
                animeDto.id(),
                animeDto.title(),
                animeDto.genre(),
                animeDto.releaseYear(),
                animeDto.episodes(),
                animeDto.rating()
        );
    }
}
