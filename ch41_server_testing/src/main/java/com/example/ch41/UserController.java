package com.example.ch41;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }
    @GetMapping("/{username}")
    public String get(@PathVariable String username) { return service.findByLogin(username).getLogin(); }
    @PostMapping
    public ResponseEntity<String> create(@RequestBody java.util.Map<String, String> body) {
        var user = service.create(body.get("login"), body.get("email"));
        var loc = ServletUriComponentsBuilder.fromCurrentRequest().path("/{u}").buildAndExpand(user.getLogin()).toUri();
        return ResponseEntity.created(loc).body(user.getLogin());
    }
}
