package ialsaudi.config;

import ialsaudi.service.AnimeService;
import ialsaudi.web.controller.AboutUsController;
import ialsaudi.web.controller.AnimeListController;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.handler.BeanNameUrlHandlerMapping;
import org.springframework.web.servlet.handler.SimpleUrlHandlerMapping;
import org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter;
import org.springframework.web.servlet.mvc.SimpleControllerHandlerAdapter;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import java.util.Map;

/*
* The Interceptor is commented, it will be used in the second task
* */

/** No @EnableWebMvc: every component is declared here by hand. */
//@EnableWebMvc
@Configuration
@ComponentScan("ialsaudi.web")
public class WebConfig implements WebMvcConfigurer {

    // ---------- HandlerMappings: who handles this URL? ----------
    @Bean
    RequestMappingHandlerMapping requestMappingHandlerMapping() {
        var mapping = new RequestMappingHandlerMapping(); // reads @GetMapping etc.
        mapping.setOrder(0);
        return mapping;
    }

    @Bean
    BeanNameUrlHandlerMapping beanNameUrlHandlerMapping() {
        var mapping = new BeanNameUrlHandlerMapping(); // bean name is the URL (AnimeListController)
        mapping.setOrder(1);
        return mapping;
    }

    @Bean
    SimpleUrlHandlerMapping simpleUrlHandlerMapping() {
        var mapping = new SimpleUrlHandlerMapping();
        mapping.setUrlMap(Map.of("/about-us", aboutUsController()));
        mapping.setOrder(2);
        return mapping;
    }

    // ---------- HandlerAdapters: how do I call it? ----------
    @Bean
    RequestMappingHandlerAdapter requestMappingHandlerAdapter() {
        var adapter = new RequestMappingHandlerAdapter();  // annotated methods
        return adapter;
    }

    @Bean
    SimpleControllerHandlerAdapter simpleControllerHandlerAdapter() {
        return new SimpleControllerHandlerAdapter();        // Controller interface
    }

    @Bean
    HttpRequestHandlerAdapter httpRequestHandlerAdapter() {
        return new HttpRequestHandlerAdapter();             // HttpRequestHandler
    }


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


//    // -------- HttpInterceptor: Filter for controllers
//    @Bean
//    LoggingInterceptor loggingInterceptor() {
//        return new LoggingInterceptor();
//    }
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        System.out.println("ADD INTERCEPTOR CALLED");
//        registry.addInterceptor(loggingInterceptor())
//                .addPathPatterns("/home", "/about-us");
//    }
}
