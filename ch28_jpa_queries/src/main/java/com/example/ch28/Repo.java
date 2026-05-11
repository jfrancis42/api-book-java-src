package com.example.ch28;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name = "repos",
    uniqueConstraints = @UniqueConstraint(columnNames = {"owner_id", "name"}))
public class Repo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id")
    private User owner;
    @Column(nullable = false, length = 100)
    private String name;
    @Column(name = "full_name", nullable = false, length = 141)
    private String fullName;
    private String description;
    @Column(name = "stargazers_count", nullable = false)
    private int stargazersCount = 0;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();
    protected Repo() {}
    public Repo(User owner, String name, String description) {
        this.owner = owner; this.name = name;
        this.fullName = owner.getLogin() + "/" + name;
        this.description = description;
    }
    public Long getId() { return id; }
    public User getOwner() { return owner; }
    public String getName() { return name; }
    public String getFullName() { return fullName; }
    public String getDescription() { return description; }
    public int getStargazersCount() { return stargazersCount; }
}
