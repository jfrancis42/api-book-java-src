package com.example.ch12;

import java.util.HashMap;
import java.util.Map;

public final class LinkHeader {

    private LinkHeader() {}

    /**
     * Parses the Link header value and returns a map
     * of relation name to URL.
     */
    public static Map<String, String> parse(String header) {
        var result = new HashMap<String, String>();
        if (header == null || header.isBlank()) {
            return result;
        }

        for (String part : header.split(",\\s*")) {
            part = part.trim();
            int semiIdx = part.indexOf(';');
            if (semiIdx < 0) continue;

            String urlPart =
                part.substring(0, semiIdx).trim();
            String relPart =
                part.substring(semiIdx + 1).trim();

            if (!urlPart.startsWith("<")
                    || !urlPart.endsWith(">")) {
                continue;
            }
            String url = urlPart
                .substring(1, urlPart.length() - 1);

            if (!relPart.startsWith("rel=\"")
                    || !relPart.endsWith("\"")) {
                continue;
            }
            String rel = relPart.substring(5,
                relPart.length() - 1);

            result.put(rel, url);
        }
        return result;
    }

    public static String next(String header) {
        return parse(header).get("next");
    }
}
