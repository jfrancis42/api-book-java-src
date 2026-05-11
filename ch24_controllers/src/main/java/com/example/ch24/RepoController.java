package com.example.ch24;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users/{username}/repos")
public class RepoController {

    @GetMapping
    public List<RepoResponse> list(
            @PathVariable String username,
            @RequestParam(defaultValue = "30") int perPage,
            @RequestParam(defaultValue = "1") int page) {
        return List.of();
    }

    @GetMapping("/{name}")
    public RepoResponse get(
            @PathVariable String username,
            @PathVariable String name) {
        return new RepoResponse(1L, name, username + "/" + name, 0, false);
    }
}
