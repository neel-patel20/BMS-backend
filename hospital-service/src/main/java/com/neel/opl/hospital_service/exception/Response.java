package com.neel.opl.hospital_service.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {

    private String message;
    private String status;
    private LocalDateTime dateTime;
    private String path;
    private Map<String, String> errors;
}
