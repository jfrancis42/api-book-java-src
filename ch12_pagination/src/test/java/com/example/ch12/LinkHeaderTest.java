package com.example.ch12;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LinkHeaderTest {

    @Test
    void parsesNextLink() {
        String header =
            "<https://api.github.com/issues?page=2>;"
            + " rel=\"next\","
            + " <https://api.github.com/issues?page=10>;"
            + " rel=\"last\"";

        Map<String, String> links =
            LinkHeader.parse(header);

        assertThat(links).containsKey("next");
        assertThat(links.get("next")).contains("page=2");
        assertThat(links).containsKey("last");
        assertThat(links.get("last")).contains("page=10");
    }

    @Test
    void parsesAllFourRelations() {
        String header =
            "<https://api.github.com/issues?page=3>;"
            + " rel=\"next\","
            + " <https://api.github.com/issues?page=2>;"
            + " rel=\"prev\","
            + " <https://api.github.com/issues?page=1>;"
            + " rel=\"first\","
            + " <https://api.github.com/issues?page=10>;"
            + " rel=\"last\"";

        Map<String, String> links =
            LinkHeader.parse(header);

        assertThat(links).containsKeys(
            "next", "prev", "first", "last");
    }

    @Test
    void returnsNullNextWhenNoNextLink() {
        String header =
            "<https://api.github.com/issues?page=9>;"
            + " rel=\"prev\"";

        assertThat(LinkHeader.next(header)).isNull();
    }

    @Test
    void handlesNullHeader() {
        assertThat(LinkHeader.next(null)).isNull();
    }

    @Test
    void handlesEmptyHeader() {
        assertThat(LinkHeader.next("")).isNull();
    }

    @Test
    void parseSingleNextLink() {
        String url = "https://api.github.com/"
            + "repos/foo/bar/issues?page=2&per_page=30";
        String header =
            "<" + url + ">; rel=\"next\"";

        assertThat(LinkHeader.next(header)).isEqualTo(url);
    }
}
