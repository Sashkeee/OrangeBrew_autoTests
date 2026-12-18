package KafkaTests;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.UUID;

public class KafkaTestClient {

    public RecordMetadata sendMessage(String topic, String key, String value)throws Exception  {
        Properties props = new Properties();
        props.setProperty("bootstrap.servers", "localhost:19092");
        props.setProperty("security.protocol", "PLAINTEXT");
        props.setProperty("key.serializer", StringSerializer.class.getName());
        props.setProperty("value.serializer", StringSerializer.class.getName());

        try (KafkaProducer<String, String> producer = new KafkaProducer<>(props)) {
            ProducerRecord<String, String> record =
                    new ProducerRecord<>(topic, key, value);
            return producer.send(record).get();

        }
    }
    public ConsumerRecord<String, String> findMessageByKey
            (String key, RecordMetadata recordMetadata){
        Properties consumerProps = new Properties();
        consumerProps.setProperty("bootstrap.servers", "localhost:19092");
        consumerProps.setProperty("security.protocol", "PLAINTEXT");
        consumerProps.setProperty("key.deserializer", StringDeserializer.class.getName());
        consumerProps.setProperty("value.deserializer", StringDeserializer.class.getName());
        consumerProps.setProperty("group.id", "aqa-" + UUID.randomUUID());
        int partition = recordMetadata.partition();
        long offset = recordMetadata.offset();
        String newTopic = recordMetadata.topic();
        TopicPartition topicPartition = new TopicPartition(newTopic, partition);
        try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(consumerProps)) {
            consumer.assign(List.of(topicPartition));
            consumer.seek(topicPartition, offset);
            for (int i = 0; i < 5; i++) {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofSeconds(2));
                for (ConsumerRecord<String, String> message : records) {
                    if (key.equals(message.key())) {
                        return message;
                    }
                }
            }
            return null;
        }

    }

}
