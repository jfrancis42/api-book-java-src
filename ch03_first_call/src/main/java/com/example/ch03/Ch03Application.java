package com.example.ch03;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Ch03Application {

    private static final Logger log =
        LoggerFactory.getLogger(Ch03Application.class);

    public static void main(String[] args) {
        SpringApplication.run(Ch03Application.class, args);
    }

    @Bean
    CommandLineRunner run(ZenClient zen) {
        return args -> {
            String wisdom = zen.fetchZen();
            log.info("GitHub says: {}", wisdom);
        };
    }
}
