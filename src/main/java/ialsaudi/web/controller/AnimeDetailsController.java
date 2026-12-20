package ialsaudi.web.controller;

import ialsaudi.exception.AnimeNotFoundException;
import ialsaudi.model.Anime;
import ialsaudi.service.AnimeService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AnimeDetailsController {

    private final AnimeService animeService;

    public AnimeDetailsController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping("/anime/{id}")
    public String getAnimeById(@PathVariable Long id, Model model) {

        Anime anime = animeService.findById(id);

        model.addAttribute("anime", anime);

        return "anime-details";
    }

    @ExceptionHandler(AnimeNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String animeNotFound(AnimeNotFoundException ex, Model model) {
        model.addAttribute("text", ex.getMessage());
        return "anime-not-found";
    }
}
