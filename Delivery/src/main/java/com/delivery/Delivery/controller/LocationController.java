package com.delivery.Delivery.controller;

import com.delivery.Delivery.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    KafkaService kafkaService;

    @PostMapping("/update")
    public ResponseEntity<?> updateLocation(){

        for(int i=0; i< 1000000; i++){
            this.kafkaService.updateLocation("("+ Math.random() * 1000+ " , "+ Math.random() * 1000+")");
            System.out.println("__________________________________________");
        }

        return new ResponseEntity<>(Map.of("message", "Location updated"), HttpStatus.OK);
    }
}
