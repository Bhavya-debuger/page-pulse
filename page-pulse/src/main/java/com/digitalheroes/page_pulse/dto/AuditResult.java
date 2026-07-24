package com.digitalheroes.page_pulse.dto;

public class AuditResult {
    private String url;
    private String title;
    private String metaDescription;
    private int h1Count;
    private int h2Count;
    private int totalLinks;
    private int imagesWithoutAlt;
    private int approximateWordCount;
    private long loadTimeMs; // Page response time
    private String statusMessage;

    // Constructors, Getters & Setters
    public AuditResult() {}

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMetaDescription() { return metaDescription; }
    public void setMetaDescription(String metaDescription) { this.metaDescription = metaDescription; }

    public int getH1Count() { return h1Count; }
    public void setH1Count(int h1Count) { this.h1Count = h1Count; }

    public int getH2Count() { return h2Count; }
    public void setH2Count(int h2Count) { this.h2Count = h2Count; }

    public int getTotalLinks() { return totalLinks; }
    public void setTotalLinks(int totalLinks) { this.totalLinks = totalLinks; }

    public int getImagesWithoutAlt() { return imagesWithoutAlt; }
    public void setImagesWithoutAlt(int imagesWithoutAlt) { this.imagesWithoutAlt = imagesWithoutAlt; }

    public int getApproximateWordCount() { return approximateWordCount; }
    public void setApproximateWordCount(int approximateWordCount) { this.approximateWordCount = approximateWordCount; }

    public long getLoadTimeMs() { return loadTimeMs; }
    public void setLoadTimeMs(long loadTimeMs) { this.loadTimeMs = loadTimeMs; }

    public String getStatusMessage() { return statusMessage; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }
}