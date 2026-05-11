package com.example.ch41;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock UserRepository users;
    @InjectMocks UserService service;

    @Test
    void findByLoginReturnsUser() {
        var user = new User("alice", "alice@example.com");
        when(users.findByLogin("alice")).thenReturn(Optional.of(user));

        var result = service.findByLogin("alice");
        assertThat(result.getLogin()).isEqualTo("alice");
    }

    @Test
    void findByLoginThrows404WhenMissing() {
        when(users.findByLogin("ghost")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findByLogin("ghost"))
            .isInstanceOf(ResponseStatusException.class)
            .hasMessageContaining("404");
    }

    @Test
    void createSavesUser() {
        var user = new User("bob", "bob@example.com");
        when(users.existsByLogin("bob")).thenReturn(false);
        when(users.save(any())).thenReturn(user);

        var result = service.create("bob", "bob@example.com");
        assertThat(result.getLogin()).isEqualTo("bob");
    }

    @Test
    void createThrows409WhenLoginTaken() {
        when(users.existsByLogin("alice")).thenReturn(true);

        assertThatThrownBy(() -> service.create("alice", "a@example.com"))
            .isInstanceOf(ResponseStatusException.class)
            .hasMessageContaining("409");
    }
}
