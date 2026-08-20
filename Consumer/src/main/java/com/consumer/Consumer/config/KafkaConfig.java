package com.consumer.Consumer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConfig {

    @KafkaListener(topics = AppConstraints.LOCATION_UPDATE_TOPIC , groupId =  AppConstraints.GROUP_ID)
    public void updatedLocation(String value){
        System.out.println("Updated location: " + value);
    }
}
