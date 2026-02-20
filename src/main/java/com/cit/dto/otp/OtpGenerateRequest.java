
package com.cit.dto.otp;

import lombok.Data;

@Data
public class OtpGenerateRequest {
    private String idNumber;
    private String phoneNumber;
}
