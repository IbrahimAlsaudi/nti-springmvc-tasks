package ialsaudi.config;

import ialsaudi.web.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@EnableWebMvc
@Configuration
@ComponentScan(basePackages = {"ialsaudi.web", "ialsaudi.domain.mapper"})
public class WebConfig implements WebMvcConfigurer {

    // -------- HttpInterceptor: Filter for controllers
    @Bean
    LoggingInterceptor loggingInterceptor() {
        return new LoggingInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        System.out.println("ADD INTERCEPTOR CALLED");
        registry.addInterceptor(loggingInterceptor())
                .addPathPatterns("/api/anime");
    }

}
