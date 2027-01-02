package com.aureon.auth.service;

import com.aureon.auth.dto.response.PingResponse;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;

@Service
public class PingService {

    private final Clock clock;

    public PingService(Clock clock) {
        this.clock = clock;
    }

    public PingResponse ping() {
        return new PingResponse("auth-service", "OK", Instant.now(clock));
    }
}
