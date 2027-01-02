package com.aureon.auth.service;

import com.aureon.auth.dto.request.RegistrationRequest;
import com.aureon.auth.dto.response.RegistrationResponse;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class RegistrationService {

    public RegistrationResponse register(RegistrationRequest request){
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        return new RegistrationResponse(email);
    }
}
