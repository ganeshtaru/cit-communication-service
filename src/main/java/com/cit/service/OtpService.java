
package com.cit.service;

import com.cit.dto.otp.OtpGenerateRequest;
import com.cit.dto.otp.OtpVerifyRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final RestTemplate restTemplate;

    @Value("${cit.otp-api-key}")
    private String apiKey;

    @Value("${cit.otp.base-url}")
    private String baseUrl;

    public String generate(OtpGenerateRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // ✅ EXACT header as per Postman
        headers.set("x-api-key", apiKey);

        HttpEntity<OtpGenerateRequest> entity =
                new HttpEntity<>(request, headers);

        return restTemplate.postForObject(
                baseUrl + "/authv1/otp/generate",
                entity,
                String.class
        );
    }

    public String verify(OtpVerifyRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // ✅ SAME header
        headers.set("x-api-key", apiKey);

        HttpEntity<OtpVerifyRequest> entity =
                new HttpEntity<>(request, headers);

        return restTemplate.postForObject(
                baseUrl + "/authv1/otp/verify",
                entity,
                String.class
        );
    }
}
