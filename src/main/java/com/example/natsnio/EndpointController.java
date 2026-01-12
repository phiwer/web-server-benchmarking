package com.example.natsnio;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class EndpointController {

    final static Logger LOGGER = LoggerFactory.getLogger(EndpointController.class);

    private final NatsClient natsClient;

    public EndpointController(final NatsClient natsClient) {
        this.natsClient = natsClient;
    }

    @GetMapping("/endpoint")
    public ResponseEntity<String> endpoint() throws InterruptedException {
        final String response = natsClient.request("game.message", "hello world");
        if (Objects.nonNull(response)) {
            LOGGER.warn("Response is null");
        }
        //Thread.sleep(500);
        return ResponseEntity.ok("hello world");
    }

    @GetMapping("/name")
    public ResponseEntity<String> getThreadName() {
        return ResponseEntity.ok(Thread.currentThread().toString());
    }
}
