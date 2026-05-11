package com.example.ch43;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
@SpringBootApplication
@EnableCaching
public class Ch43Application {
    public static void main(String[] args) { SpringApplication.run(Ch43Application.class, args); }
}
