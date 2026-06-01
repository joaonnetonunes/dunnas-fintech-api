package com.dunnas.test.kafka.consumer;

import com.dunnas.test.kafka.dto.TransactionEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TransactionConsumer {

    @KafkaListener(
            topics = "transactions",
            groupId = "dunnas-group"
    )
    public void consume(TransactionEvent event) {

        log.info(
                "Transaction received: {}",
                event.getTransactionId()
        );
    }
}