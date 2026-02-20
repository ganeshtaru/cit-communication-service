
package com.cit.dto.otp;

import lombok.Data;

@Data
public class OtpVerifyRequest {
    private String phoneNumber;
    private String idNumber;
    private String otp;
}
