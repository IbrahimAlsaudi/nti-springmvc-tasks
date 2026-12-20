package ialsaudi.service;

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

    public AnimeService(AnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
    }

    @Transactional(readOnly = true)
    public List<Anime> findAll() {
        return animeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Anime findById(Long id) {
        try {
            return animeRepository.findById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new AnimeNotFoundException(id);
        }
    }

    @Transactional
    public int addAnime(Anime anime) {
        return animeRepository.addAnime(anime);
    }
}