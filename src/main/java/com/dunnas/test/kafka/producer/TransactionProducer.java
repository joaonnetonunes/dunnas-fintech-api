package com.dunnas.test.kafka.producer;

import com.dunnas.test.kafka.dto.TransactionEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransactionProducer {

    private static final String TOPIC = "transactions";

    private final KafkaTemplate<String, TransactionEvent> kafkaTemplate;

    public void publish(TransactionEvent event) {

        kafkaTemplate.send(
                TOPIC,
                event.getTransactionId().toString(),
                event
        );
    }
}