package com.example.ch35;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/v1/users")
public class UserControllerV1 {
    @GetMapping("/{username}")
    public UserResponseV1 get(@PathVariable String username) {
        return new UserResponseV1(username, username + "@example.com");
    }
}
