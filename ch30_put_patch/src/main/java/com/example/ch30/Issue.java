package com.example.ch30;
import jakarta.persistence.*;
@Entity @Table(name = "issues")
public class Issue {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private int number;
    @Column(nullable = false, length = 256) private String title;
    @Column(columnDefinition = "TEXT") private String body;
    @Column(nullable = false, length = 10) private String state = "open";
    protected Issue() {}
    public Issue(int number, String title, String body) { this.number = number; this.title = title; this.body = body; }
    public Long getId() { return id; }
    public int getNumber() { return number; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
    public String getState() { return state; }
    public void setTitle(String t) { title = t; }
    public void setBody(String b) { body = b; }
    public void close() { state = "closed"; }
    public void reopen() { state = "open"; }
}
