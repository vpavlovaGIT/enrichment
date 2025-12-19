package main.java.example.service;

import main.java.example.enrichment.Enricher;
import main.java.example.enrichment.EnrichmentResult;
import main.java.example.dto.Message;
import main.java.example.repository.ProcessedMessagesStorage;
import java.util.List;

public class EnrichmentService {

    private final List<Enricher> enrichers;
    private final ProcessedMessagesStorage storage;

    public EnrichmentService(List<Enricher> enrichers,
                             ProcessedMessagesStorage storage) {
        this.enrichers = enrichers;
        this.storage = storage;
    }

    public String enrich(Message message) {
        for (Enricher enricher : enrichers) {
            if (enricher.supports(message.getEnrichmentType())) {
                EnrichmentResult result = enricher.enrich(message.getContent());
                storage.add(result);
                return result.getContent();
            }
        }

        storage.add(new EnrichmentResult(false, message.getContent()));
        return message.getContent();
    }
}

