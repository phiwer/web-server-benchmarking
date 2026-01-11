package com.example.natsnio;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EndpointController {

    private final NatsClient natsClient;

    public EndpointController(final NatsClient natsClient) {
        this.natsClient = natsClient;
    }

    @GetMapping("/endpoint")
    public ResponseEntity<String> endpoint() throws InterruptedException {
        //natsClient.publish("my.test.subject", "hello world");
        Thread.sleep(500);
        return ResponseEntity.ok("hello world");
    }

    @GetMapping("/name")
    public ResponseEntity<String> getThreadName() {
        return ResponseEntity.ok(Thread.currentThread().toString());
    }
}
