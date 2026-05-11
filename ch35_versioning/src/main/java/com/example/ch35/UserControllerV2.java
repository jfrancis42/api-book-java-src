package com.example.ch35;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/v2/users")
public class UserControllerV2 {
    @GetMapping("/{username}")
    public UserResponseV2 get(@PathVariable String username) {
        return new UserResponseV2(username, username + "@example.com", 5);
    }
}
