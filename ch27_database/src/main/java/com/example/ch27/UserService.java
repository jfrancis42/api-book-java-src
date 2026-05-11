package com.example.ch27;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
public class UserService {
    private final UserRepository users;
    public UserService(UserRepository users) { this.users = users; }
    public User findByLogin(String login) {
        return users.findByLogin(login)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found: " + login));
    }
    public User create(String login, String email) {
        if (users.existsByLogin(login))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Login already taken: " + login);
        return users.save(new User(login, email));
    }
}
