package com.example.ch41;
import jakarta.persistence.*;
@Entity @Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(unique = true, nullable = false) private String login;
    @Column(nullable = false) private String email;
    protected User() {}
    public User(String login, String email) { this.login = login; this.email = email; }
    public Long getId() { return id; }
    public String getLogin() { return login; }
    public String getEmail() { return email; }
}
