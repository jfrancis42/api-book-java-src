package com.example.ch40;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
@SpringBootApplication
@EnableAsync
public class Ch40Application {
    public static void main(String[] args) { SpringApplication.run(Ch40Application.class, args); }
}
