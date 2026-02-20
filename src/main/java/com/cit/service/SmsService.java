
package com.cit.service;

import com.cit.dto.sms.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class SmsService {

    private final RestTemplate restTemplate;

    @Value("${cit.api-key}")
    private String apiKey;

    @Value("${cit.sms.base-url}")
    private String baseUrl;

    public String sendSms(SendSmsRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-api-key", apiKey);

        HttpEntity<SendSmsRequest> entity = new HttpEntity<>(request, headers);
        return restTemplate.postForObject(baseUrl + "/sms/send", entity, String.class);
    }

    public String sendBulkSms(BulkSmsRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-api-key", apiKey);

        HttpEntity<BulkSmsRequest> entity = new HttpEntity<>(request, headers);
        return restTemplate.postForObject(baseUrl + "/sms/send-bulk", entity, String.class);
    }
}
