
package com.cit.controller;

import com.cit.dto.otp.*;
import com.cit.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/authv1/otp")
@RequiredArgsConstructor
public class OtpController {

    private final OtpService service;

    @PostMapping("/generate")
    public String generate(@RequestBody OtpGenerateRequest request) {
        return service.generate(request);
    }

    @PostMapping("/verify")
    public String verify(@RequestBody OtpVerifyRequest request) {
        return service.verify(request);
    }
}
