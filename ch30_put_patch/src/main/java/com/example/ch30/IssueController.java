package com.example.ch30;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/issues")
public class IssueController {
    private final IssueRepository issues;
    public IssueController(IssueRepository issues) { this.issues = issues; }
    @PatchMapping("/{number}")
    public IssueResponse patch(@PathVariable int number, @RequestBody PatchIssueRequest req) {
        var issue = issues.findByNumber(number)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (req.title() != null) issue.setTitle(req.title());
        if (req.body() != null) issue.setBody(req.body());
        if ("closed".equals(req.state())) issue.close();
        else if ("open".equals(req.state())) issue.reopen();
        return IssueResponse.from(issues.save(issue));
    }
}
