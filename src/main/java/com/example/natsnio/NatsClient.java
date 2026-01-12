package com.example.natsnio;

import io.nats.client.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Objects;

@Service
public class NatsClient {
    private Connection conn;

    public NatsClient() throws IOException, InterruptedException {
        connect();
    }

    private void connect() throws IOException, InterruptedException {
        String natsURL = System.getenv("NATS_URL");
        if (natsURL == null) {
            natsURL = "nats://127.0.0.1:4222";
        }

        final Options options = Options.builder()
                .server(natsURL)
                        .connectionListener(connectionListener)
                        .build();

        Nats.connectAsynchronously(options, true);
    }

    public void publish(final String subject, final String message) {
        conn.publish(subject, message.getBytes(StandardCharsets.UTF_8));
    }

    public String request(final String subject, final String message) throws InterruptedException {
        Message msg = conn.request(subject, message.getBytes(), Duration.ofSeconds(20));
        if (Objects.nonNull(msg)) {
            return new String(msg.getData());
        }

        return null;
    }

    private ConnectionListener connectionListener = new ConnectionListener() {

        @Override
        public void connectionEvent(final Connection connection, final Events events) {
            conn = connection;
        }
    };
}
