package com.example.ch29;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service
public class IssueService {
    private final IssueRepository issues;
    private final RepoRepository repos;
    public IssueService(IssueRepository issues, RepoRepository repos) {
        this.issues = issues; this.repos = repos;
    }
    @Transactional
    public Issue create(String owner, String repoName, String title, String body) {
        var repo = repos.findByOwnerLoginAndName(owner, repoName)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Repo not found"));
        int number = issues.countByRepo(repo).intValue() + 1;
        return issues.save(new Issue(repo, number, title, body));
    }
}
