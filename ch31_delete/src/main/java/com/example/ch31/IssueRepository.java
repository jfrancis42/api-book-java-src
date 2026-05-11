package com.example.ch31;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface IssueRepository extends JpaRepository<Issue, Long> {
    Optional<Issue> findByNumber(int number);
}
