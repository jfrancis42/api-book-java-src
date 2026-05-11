package com.example.ch29;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
@RestController
@RequestMapping("/repos/{owner}/{repo}/issues")
public class IssueController {
    private final IssueService service;
    public IssueController(IssueService service) { this.service = service; }
    @PostMapping
    public ResponseEntity<IssueResponse> create(
            @PathVariable String owner, @PathVariable String repo,
            @Valid @RequestBody CreateIssueRequest req) {
        var issue = service.create(owner, repo, req.title(), req.body());
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{number}").buildAndExpand(issue.getNumber()).toUri();
        return ResponseEntity.created(location).body(IssueResponse.from(issue));
    }
}
