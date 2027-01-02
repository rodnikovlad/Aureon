package com.aureon.auth.service;

import com.aureon.auth.dto.response.PingResponse;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PingServiceTest {

    @Test
    void pingReturnsStatusOkAndCurrentTime() {
        Instant now =  Instant.parse("2026-01-01T10:00:00Z");
        Clock clock = Clock.fixed(now, ZoneOffset.UTC);
        PingService pingService = new PingService(clock);

        PingResponse pingResponse = pingService.ping();

        assertEquals("OK", pingResponse.status());
        assertEquals(now, pingResponse.currentTime());
        assertEquals("auth-service", pingResponse.serviceName());
    }
}
