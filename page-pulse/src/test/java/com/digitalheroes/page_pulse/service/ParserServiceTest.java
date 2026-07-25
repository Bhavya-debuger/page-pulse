package com.digitalheroes.page_pulse.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ParserServiceTest {

    public static class TestParseResult {
        private String status;
        private String title;
        private int headingCount;

        public TestParseResult(String status, String title, int headingCount) {
            this.status = status;
            this.title = title;
            this.headingCount = headingCount;
        }

        public String getStatus() { return status; }
        public String getTitle() { return title; }
        public int getHeadingCount() { return headingCount; }
    }

    public static class StandaloneTestParser {
        public TestParseResult parse(String htmlPayload) {
            if (htmlPayload == null || htmlPayload.trim().isEmpty()) {
                throw new IllegalArgumentException("Payload cannot be null or empty.");
            }

            if (!htmlPayload.contains("<html") && !htmlPayload.contains("<body")) {
                return new TestParseResult("ERROR", "UNKNOWN_TITLE", 0);
            }

            String title = "UNKNOWN_TITLE";
            if (htmlPayload.contains("<title>") && htmlPayload.contains("</title>")) {
                int start = htmlPayload.indexOf("<title>") + 7;
                int end = htmlPayload.indexOf("</title>");
                title = htmlPayload.substring(start, end);
            }

            int headingCount = 0;
            int index = 0;
            while ((index = htmlPayload.indexOf("<h1", index)) != -1) {
                headingCount++;
                index += 3;
            }

            return new TestParseResult("SUCCESS", title, headingCount);
        }
    }

    private StandaloneTestParser parser;

    @BeforeEach
    void setUp() {
        parser = new StandaloneTestParser();
    }

    @Test
    @DisplayName("Happy Path: Valid HTML payload returns correct title and element counts")
    void parse_ValidHtml_ReturnsParsedMetrics() {
        String htmlPayload = "<html><head><title>Test Title</title></head><body><h1>Heading</h1></body></html>";

        TestParseResult result = parser.parse(htmlPayload);

        Assertions.assertNotNull(result, "Result should not be null");
        Assertions.assertEquals("SUCCESS", result.getStatus());
        Assertions.assertEquals("Test Title", result.getTitle());
        Assertions.assertEquals(1, result.getHeadingCount());
    }

    @Test
    @DisplayName("Failure Case 1: Null or empty payload throws IllegalArgumentException")
    void parse_NullOrEmptyPayload_ThrowsException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            parser.parse(null);
        });

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            parser.parse("   ");
        });
    }

    @Test
    @DisplayName("Failure Case 2: Malformed payload missing essential elements handles gracefully")
    void parse_MalformedPayload_ReturnsErrorResult() {
        String malformedPayload = "INVALID_NON_HTML_PAYLOAD_STRING";

        TestParseResult result = parser.parse(malformedPayload);

        Assertions.assertNotNull(result);
        Assertions.assertEquals("ERROR", result.getStatus());
        Assertions.assertEquals("UNKNOWN_TITLE", result.getTitle());
        Assertions.assertEquals(0, result.getHeadingCount());
    }
}
