package ialsaudi.web.controller;

import ialsaudi.model.Anime;
import ialsaudi.service.AnimeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.View;

@Controller
public class AddAnimeController {

    private final AnimeService animeService;

    public AddAnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @PostMapping("/anime/add")
    public String addAnime(@Valid @ModelAttribute Anime anime,
                           BindingResult result) {

        System.out.println("Received anime: " + anime);

        if (result.hasErrors()) {
            result.getAllErrors().forEach(error ->
                    System.out.println(error.getDefaultMessage())
            );
            return "add-anime";
        }

        System.out.println("Validation passed!");

        animeService.addAnime(anime);

        System.out.println("Anime inserted!");

        return "redirect:/anime-list";
    }

}
