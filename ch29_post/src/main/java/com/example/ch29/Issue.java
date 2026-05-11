package com.example.ch29;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name = "issues")
public class Issue {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "repo_id")
    private Repo repo;
    @Column(nullable = false) private int number;
    @Column(nullable = false, length = 256) private String title;
    @Column(columnDefinition = "TEXT") private String body;
    @Column(nullable = false, length = 10) private String state = "open";
    @Column(name = "created_at", nullable = false) private Instant createdAt = Instant.now();
    protected Issue() {}
    public Issue(Repo repo, int number, String title, String body) {
        this.repo = repo; this.number = number; this.title = title; this.body = body;
    }
    public Long getId() { return id; }
    public int getNumber() { return number; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
    public String getState() { return state; }
}
