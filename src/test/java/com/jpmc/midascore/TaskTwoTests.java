package com.jpmc.midascore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

import java.util.concurrent.CompletableFuture;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(
        partitions = 1,
        topics = { "midas-transactions" },
        brokerProperties = { "listeners=PLAINTEXT://localhost:9092", "port=9092" }
)
class TaskTwoTests {

    @Autowired
    private KafkaProducer kafkaProducer;

    @Autowired
    private FileLoader fileLoader;

    @Test
    void task_two_verifier() throws InterruptedException {
        String[] transactionLines = fileLoader.loadStrings("/test_data/poiuytrewq.uiop");

        // send one transaction first
//       CompletableFuture<Void> future1 = kafkaProducer.sendAndReturnFuture("6, 7, 122.86");
//
        // send the rest
//      kafkaProducer.send("6,7,122,86");
       CompletableFuture<?>[] futures = new CompletableFuture[transactionLines.length];
        for (int i = 0; i < transactionLines.length; i++) {
            kafkaProducer.send(transactionLines[i]);
        }

        // wait for all sends to complete
        CompletableFuture.allOf(futures).join();

//
        System.out.println("All transactions sent successfully.");
    }
}
