package com.example.ch36;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
@RestController
public class SecureController {
    @GetMapping("/public/hello") public String publicHello() { return "public"; }
    @GetMapping("/private/hello") public String privateHello(@AuthenticationPrincipal String username) { return "hello " + username; }
}
