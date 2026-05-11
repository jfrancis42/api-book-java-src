package com.example.ch17;

import com.fasterxml.jackson.dataformat.xml.annotation
    .JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation
    .JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation
    .JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "feed")
public record AtomFeed(
    String id,
    String title,
    String updated,
    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "entry")
    List<AtomEntry> entries
) {}
