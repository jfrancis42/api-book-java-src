package com.example.ch28;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
public interface RepoRepository extends JpaRepository<Repo, Long> {
    List<Repo> findByOwnerLogin(String login);
    Optional<Repo> findByOwnerLoginAndName(String ownerLogin, String name);
    boolean existsByOwnerLoginAndName(String ownerLogin, String name);
    long countByOwnerLogin(String login);
    @Query("SELECT r FROM Repo r WHERE LOWER(r.name) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(r.description) LIKE LOWER(CONCAT('%', :q, '%')) ORDER BY r.stargazersCount DESC")
    List<Repo> search(@Param("q") String query);
}
