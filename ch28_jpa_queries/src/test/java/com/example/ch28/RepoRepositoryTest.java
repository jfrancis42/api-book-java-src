package com.example.ch28;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RepoRepositoryTest {

    @Autowired
    RepoRepository repos;

    @Autowired
    UserRepository users;

    @Test
    void findByOwnerLogin() {
        var alice = users.save(new User("alice", "alice@example.com"));
        repos.save(new Repo(alice, "hello-world", "A test repo"));
        repos.save(new Repo(alice, "utils", "Utilities"));

        var found = repos.findByOwnerLogin("alice");

        assertThat(found).hasSize(2);
        assertThat(found).extracting(Repo::getName)
            .containsExactlyInAnyOrder("hello-world", "utils");
    }

    @Test
    void existsByOwnerAndName() {
        var bob = users.save(new User("bob", "bob@example.com"));
        repos.save(new Repo(bob, "my-lib", null));

        assertThat(repos.existsByOwnerLoginAndName("bob", "my-lib")).isTrue();
        assertThat(repos.existsByOwnerLoginAndName("bob", "other")).isFalse();
    }

    @Test
    void searchByNameOrDescription() {
        var alice = users.save(new User("alice2", "alice2@example.com"));
        repos.save(new Repo(alice, "spring-utils", "Spring utilities"));
        repos.save(new Repo(alice, "go-tools", "Go lang tools"));

        var results = repos.search("spring");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("spring-utils");
    }
}
