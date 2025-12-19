package main.java.example.dto;

public class Message {
    private final String content;
    private final EnrichmentType enrichmentType;

    public Message(String content, EnrichmentType enrichmentType) {
        this.content = content;
        this.enrichmentType = enrichmentType;
    }

    public String getContent() {
        return content;
    }

    public EnrichmentType getEnrichmentType() {
        return enrichmentType;
    }

    public enum EnrichmentType {
        MSISDN
    }
}
