package com.aureon.auth.dto;

import java.time.Instant;

public record PingResponse(String serviceName, String status, Instant currentTime) {}
