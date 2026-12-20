package ialsaudi.config;

import ialsaudi.service.AnimeService;
import ialsaudi.web.controller.AboutUsController;
import ialsaudi.web.controller.AnimeListController;
import ialsaudi.web.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import java.util.Map;

@EnableWebMvc
@Configuration
@ComponentScan("ialsaudi.web")
public class WebConfig implements WebMvcConfigurer {

    // ---------- Handlers that are not annotated ----------
    @Bean
    AboutUsController aboutUsController() {
        return new AboutUsController();
    }

    @Bean("/anime-list")
    AnimeListController animeListController(AnimeService animeService) {
        return new AnimeListController(animeService);
    }

    // ---------- ViewResolver: view name -> View ----------
    @Bean
    ViewResolver viewResolver() {
        return new InternalResourceViewResolver("/WEB-INF/views/", ".jsp");
    }


    // -------- HttpInterceptor: Filter for controllers
    @Bean
    LoggingInterceptor loggingInterceptor() {
        return new LoggingInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        System.out.println("ADD INTERCEPTOR CALLED");
        registry.addInterceptor(loggingInterceptor())
                .addPathPatterns("/home", "/about-us");
    }
}
