package KafkaTests;

import OrangeBrew.Data.TestData;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.UUID;

public class KafkaMessageTest {
    TestData testData = new TestData();
    @DisplayName("Отправка сообщения в топик и проверка его доставки")
    @ParameterizedTest (name = "Отправленное сообщение: {0}")
    @ValueSource(strings = {"Message 1", "Message 2"})
    void kafkaMessageTest(String value) throws Exception {
        int partition = 0;
        long offset = 0;
        String key = UUID.randomUUID().toString();
        KafkaTestClient kafkaTestClient = new KafkaTestClient();
        RecordMetadata recordMetadata = kafkaTestClient.sendMessage(testData.topic, key, value);
        partition = recordMetadata.partition();
        offset = recordMetadata.offset();
        System.out.println("partition: " + partition);
        System.out.println("offset: " + offset);
        ConsumerRecord<String, String> rec = kafkaTestClient.findMessageByKey(key, recordMetadata);
        Assertions.assertNotNull(rec);
        Assertions.assertEquals(value, rec.value());


    }

}
