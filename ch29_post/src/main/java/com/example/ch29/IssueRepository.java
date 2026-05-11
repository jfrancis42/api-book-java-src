package com.example.ch29;
import org.springframework.data.jpa.repository.JpaRepository;
public interface IssueRepository extends JpaRepository<Issue, Long> {
    Long countByRepo(Repo repo);
}
