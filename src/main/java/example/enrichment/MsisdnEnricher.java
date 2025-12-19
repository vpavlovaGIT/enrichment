package main.java.example.enrichment;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import main.java.example.repository.UserRepository;

import main.java.example.dto.Message;

public class  MsisdnEnricher implements Enricher {

    private final UserRepository repository;
    private final ObjectMapper mapper = new ObjectMapper();

    public MsisdnEnricher(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean supports(Message.EnrichmentType type) {
        return type == Message.EnrichmentType.MSISDN;
    }

    @Override
    public EnrichmentResult enrich(String content) {
        try {
            JsonNode root = mapper.readTree(content);

            JsonNode msisdnNode = root.get("msisdn");
            if (msisdnNode == null || !msisdnNode.isTextual()) {
                return new EnrichmentResult(false, content);
            }

            String msisdn = msisdnNode.asText();

            return repository.findByMsisdn(msisdn)
                    .map(user -> {
                        ObjectNode enrichment = mapper.createObjectNode();
                        enrichment.put("firstName", user.getFirstName());
                        enrichment.put("lastName", user.getLastName());

                        ((ObjectNode) root).set("enrichment", enrichment);
                        return new EnrichmentResult(true, root.toString());
                    })
                    .orElse(new EnrichmentResult(false, content));

        } catch (Exception e) {
            return new EnrichmentResult(false, content);
        }
    }
}

