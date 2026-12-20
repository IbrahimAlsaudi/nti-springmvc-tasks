package ialsaudi.web.controller;

import ialsaudi.model.Anime;
import ialsaudi.service.AnimeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

import java.util.List;

public class AnimeListController implements Controller {
    private final AnimeService animeService;

    public AnimeListController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @Override
    public @Nullable ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        List<Anime> animeList = animeService.findAll();
        ModelAndView mv = new ModelAndView("anime-list", "animeList", animeList);
        return mv;
    }

}
