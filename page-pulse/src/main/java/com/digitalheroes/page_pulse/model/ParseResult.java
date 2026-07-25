package com.digitalheroes.page_pulse.model;

public class ParseResult {
    private String status;
    private String title;
    private int headingCount;

    public ParseResult() {}

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getHeadingCount() { return headingCount; }
    public void setHeadingCount(int headingCount) { this.headingCount = headingCount; }
}
