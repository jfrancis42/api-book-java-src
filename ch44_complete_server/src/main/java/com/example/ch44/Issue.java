package com.example.ch44;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "issues")
public class Issue {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Size(max = 200)
    private String title;
    private String body;
    @Enumerated(EnumType.STRING)
    private State state = State.OPEN;

    public enum State { OPEN, CLOSED }

    protected Issue() {}
    public Issue(String title, String body) { this.title = title; this.body = body; }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
    public State getState() { return state; }
    public void setState(State state) { this.state = state; }
    public void setTitle(String title) { this.title = title; }
    public void setBody(String body) { this.body = body; }
}
