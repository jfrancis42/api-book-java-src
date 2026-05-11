package com.example.ch38;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface RepoRepository extends JpaRepository<Repo, Long> {
    @Query("SELECT r FROM Repo r WHERE (:q IS NULL OR LOWER(r.name) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(r.description) LIKE LOWER(CONCAT('%',:q,'%'))) AND (:lang IS NULL OR r.language = :lang)")
    Page<Repo> search(@Param("q") String q, @Param("lang") String language, Pageable pageable);
}
