package com.example.ch44;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
@SpringBootApplication
@EnableAsync
public class Ch44Application {
    public static void main(String[] args) { SpringApplication.run(Ch44Application.class, args); }
}
