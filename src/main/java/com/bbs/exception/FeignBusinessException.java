package com.bbs.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FeignBusinessException extends RuntimeException{

    private String code ;

    private String message ;

    private String requestId ;

    public FeignBusinessException(String message) {
        super(message);
    }

    public FeignBusinessException(String code,String message,String requestId) {
        super(message);
        this.code = code ;
        this.message = message;
        this.requestId = requestId ;
    }
}
