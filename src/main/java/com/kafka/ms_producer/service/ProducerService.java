package com.kafka.ms_producer.service;

import com.kafka.ms_producer.productor.Productor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ProducerService {

    private final Productor productor;

    public ProducerService(Productor productor) {
        this.productor = productor;
    }

    public void sendMesagge(Map<String,String> mensajes){
        LOG.info("{}",mensajes);
        for (Map.Entry<String,String> entry : mensajes.entrySet()){
            Productor.getInstance();
            productor.send(entry.getKey(), entry.getValue());
        }
    }
    private static final Logger LOG = LoggerFactory.getLogger(ProducerService.class);
}
