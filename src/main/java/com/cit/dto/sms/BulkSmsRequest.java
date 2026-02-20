
package com.cit.dto.sms;

import lombok.Data;
import java.util.List;

@Data
public class BulkSmsRequest {
    private List<String> to;
    private String message;
}
