package com.digitalheroes.page_pulse.dto;

public class AuditResponse {
    private boolean success;
    private String url;
    private int statusCode;
    private long responseTimeMs;
    private AuditData audit;

    public AuditResponse(boolean success, String url, int statusCode, long responseTimeMs, AuditData audit) {
        this.success = success;
        this.url = url;
        this.statusCode = statusCode;
        this.responseTimeMs = responseTimeMs;
        this.audit = audit;
    }

    public boolean isSuccess() { return success; }
    public String getUrl() { return url; }
    public int getStatusCode() { return statusCode; }
    public long getResponseTimeMs() { return responseTimeMs; }
    public AuditData getAudit() { return audit; }
}