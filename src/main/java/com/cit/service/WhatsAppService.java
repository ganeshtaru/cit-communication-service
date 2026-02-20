
package com.cit.service;

import com.cit.dto.whatsapp.WhatsAppTextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WhatsAppService {

    private final RestTemplate restTemplate;

    @Value("${cit.api-key}")
    private String apiKey;

    @Value("${cit.whatsapp.base-url}")
    private String baseUrl;

    @Value("${cit.whatsapp.session-id}")
    private String sessionId;

    public String sendText(String sessionId, WhatsAppTextRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.set("x-api-key", apiKey);

        String url = baseUrl + "/whatsapp/" + sessionId + "/message";

        return restTemplate.postForObject(url, new HttpEntity<>(request, headers), String.class);
    }

    public String sendMedia(String sessionId, String recipientId, String caption, MultipartFile file) {
        String url = baseUrl + "/whatsapp/" + sessionId + "/media-message";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("x-api-key", apiKey);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("recipientId", recipientId);
        body.add("caption", caption != null ? caption : "");

        try {
            body.add("file", new MultipartInputStreamFileResource(file));
        } catch (IOException e) {
            // Handle exception, for example:
            throw new RuntimeException("Failed to process file", e);
        }

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        return restTemplate.postForObject(url, requestEntity, String.class);
    }


}
