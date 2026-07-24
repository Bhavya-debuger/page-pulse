package com.digitalheroes.page_pulse.dto;

public class AuditData {
    private String pageTitle;
    private String metaDescription;
    private int h1Count;
    private int imagesMissingAlt;
    private int approximateWordCount;

    public AuditData(String pageTitle, String metaDescription, int h1Count, int imagesMissingAlt, int approximateWordCount) {
        this.pageTitle = pageTitle;
        this.metaDescription = metaDescription;
        this.h1Count = h1Count;
        this.imagesMissingAlt = imagesMissingAlt;
        this.approximateWordCount = approximateWordCount;
    }

    public String getPageTitle() { return pageTitle; }
    public String getMetaDescription() { return metaDescription; }
    public int getH1Count() { return h1Count; }
    public int getImagesMissingAlt() { return imagesMissingAlt; }
    public int getApproximateWordCount() { return approximateWordCount; }
}