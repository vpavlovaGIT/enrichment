import main.java.example.dto.Message;
import main.java.example.dto.User;
import main.java.example.enrichment.MsisdnEnricher;
import main.java.example.repository.ProcessedMessagesStorage;
import main.java.example.repository.UserRepository;
import main.java.example.service.EnrichmentService;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;

class EnrichmentServiceE2ETest {

    @Test
    void shouldWorkCorrectlyInMultiThreadedEnvironment() throws Exception {
        UserRepository repository = new UserRepository();
        repository.put("88005553535", new User("Ivan", "Ivanov"));

        ProcessedMessagesStorage storage = new ProcessedMessagesStorage();

        EnrichmentService service = new EnrichmentService(
                List.of(new MsisdnEnricher(repository)),
                storage
        );

        int threads = 10;
        ExecutorService executor = Executors.newFixedThreadPool(threads);
        CountDownLatch latch = new CountDownLatch(threads);

        for (int i = 0; i < threads; i++) {
            executor.submit(() -> {
                try {
                    Message message = new Message(
                            """
                            {
                              "action": "button_click",
                              "page": "book_card",
                              "msisdn": "88005553535"
                            }
                            """,
                            Message.EnrichmentType.MSISDN
                    );
                    service.enrich(message);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        assertThat(storage.getEnriched()).hasSize(threads);
        assertThat(storage.getNotEnriched()).isEmpty();
    }
}
