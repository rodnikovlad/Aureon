package com.aureon.auth.controller;

import com.aureon.auth.dto.response.PingResponse;
import com.aureon.auth.dto.request.RegistrationRequest;
import com.aureon.auth.dto.response.RegistrationResponse;
import com.aureon.auth.service.PingService;
import com.aureon.auth.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
public class AuthController {

    private final PingService pingService;
    private final RegistrationService registrationService;

    public AuthController(PingService pingService, RegistrationService registrationService) {
        this.pingService = pingService;
        this.registrationService = registrationService;
    }

    @GetMapping("/ping")
    public ResponseEntity<PingResponse> ping() {
        return ResponseEntity.ok(pingService.ping());
    }

    @PostMapping("/registration")
    public ResponseEntity<RegistrationResponse>  registration(
            @Valid @RequestBody RegistrationRequest registrationRequest) {
        return ResponseEntity.status(201).body(registrationService.register(registrationRequest));
    }
}
