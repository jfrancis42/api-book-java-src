package com.example.ch27;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false, length = 39)
    private String login;
    @Column(nullable = false)
    private String email;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();
    protected User() {}
    public User(String login, String email) { this.login = login; this.email = email; }
    public Long getId() { return id; }
    public String getLogin() { return login; }
    public String getEmail() { return email; }
    public Instant getCreatedAt() { return createdAt; }
}
