package com.kafka.ms_producer.productor;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.KafkaException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

@Component
public class Productor {

    private static Productor productor;
    private KafkaProducer<String, String> kafkaProducer;

    public Productor() {
        try {
            Properties conf = new Properties();
            conf.load(new FileReader("src/main/resources/producer.properties"));
            this.kafkaProducer = new KafkaProducer<>(conf);
        } catch (IOException ioe) {
            log.error(ioe.getMessage());
        }
    }

    public void send(String key, String value) {
        try {
            ProducerRecord<String, String> record = new ProducerRecord<>(TOPIC, PARTITION, key, value);
            this.kafkaProducer.send(record);


        } catch (KafkaException ke) {
            log.error(ke.getMessage());
            this.close();
        }
    }

    public void close() {
        this.kafkaProducer.close();
    }

    public static Productor getInstance() {
        if (productor == null) {
            productor = new Productor();
        }
        return productor;
    }

    private static final String TOPIC = "ideas";
    private static final Integer PARTITION = 0;
    private static final Logger log = LoggerFactory.getLogger(Productor.class);
}
