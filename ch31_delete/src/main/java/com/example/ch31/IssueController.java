package com.example.ch31;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/issues")
public class IssueController {
    private final IssueRepository issues;
    public IssueController(IssueRepository issues) { this.issues = issues; }
    @DeleteMapping("/{number}")
    public ResponseEntity<Void> delete(@PathVariable int number) {
        var issue = issues.findByNumber(number)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        issues.delete(issue);
        return ResponseEntity.noContent().build();
    }
}
