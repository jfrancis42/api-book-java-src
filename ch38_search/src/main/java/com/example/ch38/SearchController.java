package com.example.ch38;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/search")
public class SearchController {
    private final RepoRepository repos;
    public SearchController(RepoRepository repos) { this.repos = repos; }
    @GetMapping("/repositories")
    public SearchResponse<String> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String language,
            @RequestParam(defaultValue = "30") int perPage,
            @RequestParam(defaultValue = "1") int page) {
        var pageable = PageRequest.of(page - 1, Math.min(perPage, 100), Sort.by(Sort.Direction.DESC, "starsCount"));
        var result = repos.search(q, language, pageable);
        return new SearchResponse<>(result.getTotalElements(), result.getContent().stream().map(Repo::getName).toList());
    }
}
