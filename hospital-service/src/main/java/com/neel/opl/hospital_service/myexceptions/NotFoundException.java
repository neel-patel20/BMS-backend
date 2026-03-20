package com.neel.opl.hospital_service.myexceptions;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class NotFoundException extends  RuntimeException{

    private String errorMsg;
    private HttpStatus errorCode;
    private LocalDateTime localDateTime;

    public NotFoundException(String errorMsg, HttpStatus errorCode)
    {
        this.errorCode=errorCode;
        this.errorMsg=errorMsg;
        this.localDateTime = LocalDateTime.now();
    }

}
