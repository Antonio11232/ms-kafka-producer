package com.kafka.ms_producer.controller;

import com.kafka.ms_producer.service.ProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ProducerConotroller {

    private final ProducerService producerService;

    public ProducerConotroller(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/send/message")
    public ResponseEntity<?> send(@RequestBody Map<String,String> mensajes){
        producerService.sendMesagge(mensajes);
        return ResponseEntity.ok(HttpStatus.OK);
    }

}
