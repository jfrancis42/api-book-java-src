package com.example.ch43;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/repos")
public class RepoController {
    private final RepoService service;
    public RepoController(RepoService service) { this.service = service; }

    @PostMapping
    public Repo create(@RequestBody Repo repo) {
        service.save(repo);
        return repo;
    }

    @GetMapping("/{name}")
    public ResponseEntity<Repo> get(@PathVariable String name, WebRequest request) {
        Repo repo = service.findByName(name);
        if (repo == null) return ResponseEntity.notFound().build();

        String etag = "\"" + repo.stars() + "-" + repo.name().hashCode() + "\"";
        if (request.checkNotModified(etag)) return null;

        return ResponseEntity.ok()
            .cacheControl(CacheControl.maxAge(60, TimeUnit.SECONDS))
            .eTag(etag)
            .body(repo);
    }
}
