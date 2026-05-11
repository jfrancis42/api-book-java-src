package com.example.ch25;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
@RestController
@RequestMapping("/users")
public class CreateUserController {
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest req) {
        var saved = new UserResponse(req.login(), req.email(), 0);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{username}").buildAndExpand(saved.login()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
