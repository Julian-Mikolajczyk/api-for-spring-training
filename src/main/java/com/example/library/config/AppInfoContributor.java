package com.example.library.config;

import com.example.library.service.BookService;
import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class AppInfoContributor {

    @Bean
    public InfoContributor libraryInfoContributor(BookService bookService) {
        return new InfoContributor() {
            @Override
            public void contribute(Info.Builder builder) {
                builder.withDetail("library",
                        Map.of(
                                "booksCount", bookService.count(),
                                "description", "In-memory Library API for training"
                        ));
            }
        };
    }
}
