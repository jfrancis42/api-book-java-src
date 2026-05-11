package com.example.ch36;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
@SpringBootApplication
@EnableConfigurationProperties(AuthProperties.class)
public class Ch36Application {
    public static void main(String[] args) { SpringApplication.run(Ch36Application.class, args); }
}
