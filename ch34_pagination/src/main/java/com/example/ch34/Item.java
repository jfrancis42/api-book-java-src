package com.example.ch34;
import jakarta.persistence.*;
@Entity @Table(name = "items")
public class Item {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    @Column(nullable = false) private String category;
    protected Item() {}
    public Item(String name, String category) { this.name = name; this.category = category; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
}
