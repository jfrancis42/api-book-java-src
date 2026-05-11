package com.example.ch27;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }
    @GetMapping("/{username}")
    public UserResponse get(@PathVariable String username) {
        return UserResponse.from(service.findByLogin(username));
    }
    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody CreateUserRequest req) {
        var user = service.create(req.login(), req.email());
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{username}").buildAndExpand(user.getLogin()).toUri();
        return ResponseEntity.created(location).body(UserResponse.from(user));
    }
}
