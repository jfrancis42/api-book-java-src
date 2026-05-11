package com.example.ch38;
import jakarta.persistence.*;
@Entity @Table(name = "repos")
public class Repo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    private String description;
    private String language;
    @Column(name = "stars_count", nullable = false) private int starsCount = 0;
    protected Repo() {}
    public Repo(String name, String description, String language, int stars) {
        this.name = name; this.description = description; this.language = language; this.starsCount = stars;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getLanguage() { return language; }
    public int getStarsCount() { return starsCount; }
}
