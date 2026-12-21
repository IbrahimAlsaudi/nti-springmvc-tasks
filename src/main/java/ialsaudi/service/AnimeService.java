package ialsaudi.service;

import ialsaudi.domain.dto.AnimeDto;
import ialsaudi.domain.mapper.AnimeMapper;
import ialsaudi.exception.AnimeNotFoundException;
import ialsaudi.model.Anime;
import ialsaudi.repository.AnimeRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AnimeService {

    private final AnimeRepository animeRepository;
    private final AnimeMapper mapper;

    public AnimeService(AnimeRepository animeRepository, AnimeMapper mapper) {
        this.animeRepository = animeRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<AnimeDto> findAll() {
        List<AnimeDto> all = animeRepository
                .findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
        return all;
    }

    @Transactional(readOnly = true)
    public AnimeDto findById(Long id) {
        try {
            Anime anime = animeRepository.findById(id);
            AnimeDto dto = mapper.toDto(anime);
            return dto;
        } catch (EmptyResultDataAccessException ex) {
            throw new AnimeNotFoundException(id);
        }
    }

    @Transactional
    public AnimeDto addAnime(AnimeDto dto) {
        Anime anime = mapper.toEntity(dto);
        Anime savedAnime = animeRepository.save(anime);
        return mapper.toDto(savedAnime);
    }

    @Transactional
    public AnimeDto updateAnime(AnimeDto animeDto) {
        Anime anime = mapper.toEntity(animeDto);
        Anime updatedAnime = animeRepository.update(anime);
        return mapper.toDto(updatedAnime);
    }
    @Transactional
    public void deleteAnime(Long id) {
        int affectedRows = animeRepository.deleteAnime(id);
        if (affectedRows == 0) {
            throw new AnimeNotFoundException(id);
        }
    }
}