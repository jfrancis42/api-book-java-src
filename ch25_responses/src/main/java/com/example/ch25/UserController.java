package com.example.ch25;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
@RestController
public class UserController {
    @GetMapping("/users/{username}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String username) {
        var user = new UserResponse(username, username + "@example.com", 0);
        String etag = "\"" + Integer.toHexString(user.hashCode()) + "\"";
        return ResponseEntity.ok().eTag(etag).body(user);
    }
    @DeleteMapping("/users/{username}")
    public ResponseEntity<Void> deleteUser(@PathVariable String username) {
        return ResponseEntity.noContent().build();
    }
}
