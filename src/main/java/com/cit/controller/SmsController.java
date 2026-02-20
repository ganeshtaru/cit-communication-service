
package com.cit.controller;

import com.cit.dto.sms.*;
import com.cit.service.SmsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/sms")
@RequiredArgsConstructor
public class SmsController {

    private final SmsService service;

    @PostMapping("/send")
    public String send(@RequestBody SendSmsRequest request) {
        return service.sendSms(request);
    }

    @PostMapping("/send-bulk")
    public String sendBulk(@RequestBody BulkSmsRequest request) {
        return service.sendBulkSms(request);
    }
}
