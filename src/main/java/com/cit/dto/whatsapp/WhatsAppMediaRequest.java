package com.cit.dto.whatsapp;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class WhatsAppMediaRequest {
    private String recipientId;  // example: 919766172923@c.us
    private String caption;
    private MultipartFile file;  // Spring representation for uploaded file
}
