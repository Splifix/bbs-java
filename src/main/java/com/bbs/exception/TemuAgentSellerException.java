package com.bbs.exception;


import lombok.Getter;

@Getter
public class TemuAgentSellerException extends AssertException {

    private final Integer errorCode ;

    private final String errorMsg ;

    public static TemuAgentSellerException build(Integer code, String msg, Integer errorCode, String errorMsg){
        return new TemuAgentSellerException(code, msg, errorCode, errorMsg) ;
    }

    private TemuAgentSellerException(Integer code, String msg, Integer errorCode, String errorMsg){
        super(code,msg) ;
        this.errorCode = errorCode ;
        this.errorMsg = errorMsg ;
    }

}