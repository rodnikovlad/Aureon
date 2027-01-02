package com.aureon.auth.dto.response;

import java.util.List;
import java.util.Map;

public record ErrorResponse(int status, String message, Map<String, List<String>> errors) {}
