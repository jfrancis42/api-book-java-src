package com.example.ch37;
import org.springframework.web.bind.annotation.*;
@RestController
public class HealthController {
    @GetMapping("/health") public String health() { return "OK"; }
}
