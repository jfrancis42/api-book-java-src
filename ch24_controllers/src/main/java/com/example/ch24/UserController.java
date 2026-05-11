package com.example.ch24;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/users/{username}")
    public UserResponse getUser(@PathVariable String username) {
        return new UserResponse(username, username + "@example.com", 0);
    }
}
