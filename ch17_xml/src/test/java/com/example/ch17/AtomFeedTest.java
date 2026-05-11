package com.example.ch17;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AtomFeedTest {

    private static final String XML = """
        <?xml version="1.0" encoding="UTF-8"?>
        <feed xmlns="http://www.w3.org/2005/Atom">
          <id>tag:github.com,2008:/test</id>
          <title>Test Feed</title>
          <updated>2024-01-01T00:00:00Z</updated>
          <entry>
            <id>tag:github.com,2008:v1.0</id>
            <title>v1.0.0</title>
            <updated>2024-01-01T00:00:00Z</updated>
            <author><name>octocat</name></author>
          </entry>
          <entry>
            <id>tag:github.com,2008:v2.0</id>
            <title>v2.0.0</title>
            <updated>2024-06-01T00:00:00Z</updated>
            <author><name>octocat</name></author>
          </entry>
        </feed>
        """;

    @Test
    void parsesFeed() throws Exception {
        var mapper = new XmlMapper();
        var feed = mapper.readValue(
            XML, AtomFeed.class);

        assertThat(feed.title())
            .isEqualTo("Test Feed");
        assertThat(feed.entries()).hasSize(2);
        assertThat(feed.entries().get(0).title())
            .isEqualTo("v1.0.0");
        assertThat(feed.entries().get(1).title())
            .isEqualTo("v2.0.0");
    }

    @Test
    void parsesAuthor() throws Exception {
        var mapper = new XmlMapper();
        var feed = mapper.readValue(
            XML, AtomFeed.class);

        assertThat(
            feed.entries().get(0).author().name())
            .isEqualTo("octocat");
    }

    @Test
    void parsesId() throws Exception {
        var mapper = new XmlMapper();
        var feed = mapper.readValue(
            XML, AtomFeed.class);

        assertThat(feed.id())
            .contains("github.com");
    }
}
