package main.java.example.enrichment;

import main.java.example.dto.Message;

public interface Enricher {
    boolean supports(Message.EnrichmentType type);

    /**
     * @return EnrichmentResult с флагом успеха и контентом
     */
    EnrichmentResult enrich(String content);
}

