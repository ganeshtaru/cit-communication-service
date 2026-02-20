
package com.cit.dto.whatsapp;

import lombok.Data;

@Data
public class WhatsAppTextRequest {
    private String recipient;
    private String message;
}
