package com.aureon.auth.dto.response;

import java.time.Instant;

public record PingResponse(String serviceName, String status, Instant currentTime) {}
