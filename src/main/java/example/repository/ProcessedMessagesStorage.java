package main.java.example.repository;

import main.java.example.enrichment.EnrichmentResult;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ProcessedMessagesStorage {

    private final List<String> enriched = new CopyOnWriteArrayList<>();
    private final List<String> notEnriched = new CopyOnWriteArrayList<>();

    public void add(EnrichmentResult result) {
        if (result.isEnriched()) {
            enriched.add(result.getContent());
        } else {
            notEnriched.add(result.getContent());
        }
    }

    public List<String> getEnriched() {
        return enriched;
    }

    public List<String> getNotEnriched() {
        return notEnriched;
    }
}

