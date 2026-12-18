package KafkaTests;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class NotificationDeliveryTest {
    String eventId = UUID.randomUUID().toString();
    Map<String, String> event = Map.of(
            "eventId", eventId,
            "userId", "user-42",
            "type", "TRAINING",
            "message", "Учебное уведомление"
    );

    @Test
    public void test() throws Exception{
        KafkaTestClient kafkaTestClient = new KafkaTestClient();
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(event);
        kafkaTestClient.sendMessage("orangebrew.test.aqa.notifications.v1", eventId, json);
        NotificationDb db = new NotificationDb();
        var wait = Awaitility.await().atMost(Duration.ofSeconds(5));
        wait.untilAsserted(() -> {
            Assertions.assertEquals(1, db.countNotifications(eventId));
            NotificationRow row = db.getNotificationByEventId(eventId);
            Assertions.assertEquals(eventId, row.eventId());
            Assertions.assertEquals("user-42", row.userId());
            Assertions.assertEquals("TRAINING", row.type());
            Assertions.assertEquals("Учебное уведомление", row.message());
            Assertions.assertDoesNotThrow(() -> Instant.parse(row.processedAt()));

        });

    }
}
