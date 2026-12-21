package ialsaudi.web.controller;

import ialsaudi.domain.dto.*;
import ialsaudi.domain.mapper.AnimeMapper;
import ialsaudi.model.Anime;
import ialsaudi.service.AnimeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/anime")
public class AnimeController {

    private final AnimeService service;
    private final AnimeMapper mapper;

    public AnimeController(AnimeService service, AnimeMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<GetAnimeResponseDto>> getAllAnimes() {
        List<AnimeDto> all = service.findAll();
        List<GetAnimeResponseDto> list = all.stream().map(mapper::toGetAnimeResponseDto).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    ResponseEntity<GetAnimeResponseDto> getAnimeById(@PathVariable Long id) {

        AnimeDto dto = service.findById(id);
        GetAnimeResponseDto responseDto = mapper.toGetAnimeResponseDto(dto);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnime(@PathVariable Long id) {
        service.deleteAnime(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping
    public ResponseEntity<CreateAnimeResponseDto> createAnime(@Valid @RequestBody CreateAnimeRequestDto requestDto) {
        AnimeDto animeDto = mapper.toDto(requestDto);
        AnimeDto savedAnimeDto = service.addAnime(animeDto);
        CreateAnimeResponseDto responseDto = mapper.toCreateAnimeResponseDto(savedAnimeDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateAnimeResponseDto> updateAnime(
            @PathVariable Long id,
            @Valid @RequestBody UpdateAnimeRequestDto requestDto
    ) {
        AnimeDto animeDto = mapper.toDto(id, requestDto);
        AnimeDto updatedDto = service.updateAnime(animeDto);
        UpdateAnimeResponseDto responseDto = mapper.toUpdateAnimeResponseDto(updatedDto);
        return ResponseEntity.ok(responseDto);
    }
}
