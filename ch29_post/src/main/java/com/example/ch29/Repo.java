package com.example.ch29;
import jakarta.persistence.*;
@Entity @Table(name = "repos",
    uniqueConstraints = @UniqueConstraint(columnNames = {"owner_id", "name"}))
public class Repo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "owner_id")
    private User owner;
    @Column(nullable = false, length = 100) private String name;
    protected Repo() {}
    public Repo(User owner, String name) { this.owner = owner; this.name = name; }
    public Long getId() { return id; }
    public User getOwner() { return owner; }
    public String getName() { return name; }
}
