package com.example.ch31;
import jakarta.persistence.*;
@Entity @Table(name = "issues")
public class Issue {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private int number;
    @Column(nullable = false) private String title;
    protected Issue() {}
    public Issue(int number, String title) { this.number = number; this.title = title; }
    public Long getId() { return id; }
    public int getNumber() { return number; }
}
