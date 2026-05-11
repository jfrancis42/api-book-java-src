package com.example.ch44;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class IssueService {
    private final IssueRepository repo;
    public IssueService(IssueRepository repo) { this.repo = repo; }

    public Issue create(String title, String body) { return repo.save(new Issue(title, body)); }
    public Issue get(Long id) { return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    public List<Issue> list(Issue.State state) { return state != null ? repo.findByState(state) : repo.findAll(); }
    public List<Issue> search(String q) { return repo.findByTitleContainingIgnoreCase(q); }
    public Issue patch(Long id, String title, String body, Issue.State state) {
        Issue issue = get(id);
        if (title != null) issue.setTitle(title);
        if (body != null) issue.setBody(body);
        if (state != null) issue.setState(state);
        return repo.save(issue);
    }
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        repo.deleteById(id);
    }
}
