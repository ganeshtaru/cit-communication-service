
package com.cit.dto.sms;

import lombok.Data;

@Data
public class SendSmsRequest {
    private String to;
    private String message;
}
