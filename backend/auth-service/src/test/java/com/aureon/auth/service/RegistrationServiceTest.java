package com.aureon.auth.service;

import com.aureon.auth.dto.request.RegistrationRequest;
import com.aureon.auth.dto.response.RegistrationResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationServiceTest {

    @Test
    void registrationReturnLowerCaseEmail() {
        RegistrationRequest request = new RegistrationRequest("SoMeEMAil@gmail.com", "someLongPassword911");
        RegistrationService  registrationService = new RegistrationService();
        RegistrationResponse response =  registrationService.register(request);

        assertEquals("someemail@gmail.com", response.email());
    }
}
