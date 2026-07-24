package com.digitalheroes.page_pulse.service;

import com.digitalheroes.page_pulse.dto.AuditResult;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class AuditService {

    public AuditResult performAudit(String rawUrl) {
        AuditResult result = new AuditResult();
        
        // STEP 1: Normalize & Validate URL
        String url = normalizeUrl(rawUrl);
        result.setUrl(url);

        if (url.isEmpty()) {
            result.setStatusMessage("ERROR: Please provide a valid URL.");
            return result;
        }

        long startTime = System.currentTimeMillis();

        try {
            // Jsoup connection with User-Agent & 10s Timeout
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .timeout(10000)
                    .get();

            long endTime = System.currentTimeMillis();
            
            // STEP 2: Extract Performance & SEO Audits
            
            // 1. Response Time Calculation
            result.setLoadTimeMs(endTime - startTime);

            // 2. Page Title Audit
            String title = doc.title();
            result.setTitle((title != null && !title.isBlank()) ? title.trim() : "Missing Page Title");

            // 3. Meta Description Audit
            Element metaDesc = doc.selectFirst("meta[name=description], meta[property=og:description]");
            if (metaDesc != null && metaDesc.hasAttr("content") && !metaDesc.attr("content").isBlank()) {
                result.setMetaDescription(metaDesc.attr("content").trim());
            } else {
                result.setMetaDescription("Missing Meta Description");
            }

            // 4. Heading Structure (H1, H2)
            result.setH1Count(doc.select("h1").size());
            result.setH2Count(doc.select("h2").size());

            // 5. Total Links Audit
            result.setTotalLinks(doc.select("a[href]").size());

            // 6. Image Accessibility Audit (Images missing alt text)
            Elements images = doc.select("img");
            int missingAltCount = 0;
            for (Element img : images) {
                if (!img.hasAttr("alt") || img.attr("alt").isBlank()) {
                    missingAltCount++;
                }
            }
            result.setImagesWithoutAlt(missingAltCount);

            // 7. Approximate Word Count
            result.setApproximateWordCount(calculateWordCount(doc.text()));

            // Set Status
            result.setStatusMessage("SUCCESS");

        } catch (java.net.UnknownHostException e) {
            result.setStatusMessage("ERROR: Domain name could not be resolved. Please check the domain or internet connection.");
        } catch (java.net.SocketTimeoutException e) {
            result.setStatusMessage("ERROR: Connection timed out while trying to reach the server.");
        } catch (IOException e) {
            result.setStatusMessage("ERROR: Unable to fetch page. " + e.getMessage());
        } catch (Exception e) {
            result.setStatusMessage("ERROR: An unexpected error occurred: " + e.getMessage());
        }

        return result;
    }

    private int calculateWordCount(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }
        return (int) java.util.Arrays.stream(text.trim().split("\\s+"))
                .filter(t -> !t.isBlank())
                .count();
    }

    /**
     * URL Normalization Helper
     * Cleans up spaces and prepends 'https://' if protocol is missing.
     */
    public String normalizeUrl(String url) {
        if (url == null || url.isBlank()) {
            return "";
        }

        String trimmedUrl = url.trim();

        // Fix double protocol issues if user enters htps:// or similar accidental syntax
        if (!trimmedUrl.startsWith("http://") && !trimmedUrl.startsWith("https://")) {
            trimmedUrl = "https://" + trimmedUrl;
        }

        return trimmedUrl;
    }
}