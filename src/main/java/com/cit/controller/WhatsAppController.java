
package com.cit.controller;

import com.cit.dto.whatsapp.WhatsAppTextRequest;
import com.cit.service.WhatsAppService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/whatsapp")
@RequiredArgsConstructor
public class WhatsAppController {

    private final WhatsAppService service;

    @PostMapping("/{sessionId}/message")
    public String sendText(@PathVariable String sessionId, @RequestBody WhatsAppTextRequest request) {
        return service.sendText(sessionId, request);
    }

    @PostMapping(value = "/{sessionId}/media-message", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String sendMediaMessage(
            @PathVariable String sessionId,
            @RequestParam("recipientId") String recipientId,
            @RequestParam(value = "caption", required = false) String caption,
            @RequestParam("file") MultipartFile file
    ) {
        return service.sendMedia(sessionId, recipientId, caption, file);
    }
}
