package com.example.ch44;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findByState(Issue.State state);
    List<Issue> findByTitleContainingIgnoreCase(String q);
}
