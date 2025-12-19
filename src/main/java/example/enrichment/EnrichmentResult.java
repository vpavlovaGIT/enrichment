package main.java.example.enrichment;

public class EnrichmentResult {
    private final boolean enriched;
    private final String content;

    public EnrichmentResult(boolean enriched, String content) {
        this.enriched = enriched;
        this.content = content;
    }

    public boolean isEnriched() {
        return enriched;
    }

    public String getContent() {
        return content;
    }
}
