package com.example.ch39;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
public class Ch39Application {
    public static void main(String[] args) { SpringApplication.run(Ch39Application.class, args); }
}
