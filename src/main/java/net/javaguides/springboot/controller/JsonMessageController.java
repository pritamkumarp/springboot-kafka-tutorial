package net.javaguides.springboot.controller;

import net.javaguides.springboot.kafka.KafkaJsonProducer;
import net.javaguides.springboot.payload.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/kafka")
public class JsonMessageController {
    private KafkaJsonProducer producer;

    public JsonMessageController(KafkaJsonProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestBody User user){
        producer.sendMessage(user);
        return new ResponseEntity<>("json message sent", HttpStatus.OK);
    }
}
