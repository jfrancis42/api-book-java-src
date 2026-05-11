package com.example.ch44;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/issues")
public class IssueController {
    private final IssueService service;
    public IssueController(IssueService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Issue> create(@RequestBody Map<String, String> body) {
        var issue = service.create(body.get("title"), body.get("body"));
        var loc = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(issue.getId()).toUri();
        return ResponseEntity.created(loc).body(issue);
    }

    @GetMapping
    public List<Issue> list(@RequestParam(required = false) Issue.State state) {
        return service.list(state);
    }

    @GetMapping("/search")
    public List<Issue> search(@RequestParam String q) { return service.search(q); }

    @GetMapping("/{id}")
    public Issue get(@PathVariable Long id) { return service.get(id); }

    @PatchMapping("/{id}")
    public Issue patch(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Issue.State state = body.containsKey("state") ? Issue.State.valueOf(body.get("state")) : null;
        return service.patch(id, body.get("title"), body.get("body"), state);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
