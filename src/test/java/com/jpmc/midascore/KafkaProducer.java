package com.jpmc.midascore;

import com.jpmc.midascore.foundation.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class KafkaProducer {
    private static final Logger logger = LoggerFactory.getLogger(KafkaProducer.class);

    private final String topic;
    private final KafkaTemplate<String, Transaction> kafkaTemplate;

    public KafkaProducer(@Value("${general.kafka-topic}") String topic,
                         KafkaTemplate<String, Transaction> kafkaTemplate) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String transactionLine) {
        String[] transactionData = transactionLine.split(", ");
        Transaction tx = new Transaction(
                Long.parseLong(transactionData[0]),
                Long.parseLong(transactionData[1]),
                Float.parseFloat(transactionData[2])
        );
        send(tx);
    }

    public void send(Transaction transaction) {
        // KafkaTemplate.send() returns a ListenableFuture in Spring Kafka,
        // but if using a CompletableFuture wrapper, we can do this:
        CompletableFuture<SendResult<String, Transaction>> future =
                kafkaTemplate.send(topic, Long.toString(transaction.getSenderId()), transaction);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
                logger.error("Failed to send transaction: {}", transaction, ex);
            } else {
                logger.info("Transaction sent successfully: {}", transaction);
            }
        });
    }
}
