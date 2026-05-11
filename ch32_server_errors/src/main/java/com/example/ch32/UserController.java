package com.example.ch32;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/users")
public class UserController {
    @GetMapping("/{username}")
    public String get(@PathVariable String username) {
        if ("nobody".equals(username)) throw new NotFoundException("User", username);
        return username;
    }
    @PostMapping
    public String create(@Valid @RequestBody CreateUserRequest req) {
        if ("taken".equals(req.login())) throw new ConflictException("Login already taken: " + req.login());
        return req.login();
    }
}
