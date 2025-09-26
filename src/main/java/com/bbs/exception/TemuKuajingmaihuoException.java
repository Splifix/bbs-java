package com.bbs.exception;


import lombok.Getter;

@Getter
public class TemuKuajingmaihuoException extends AssertException {

    private final Integer errorCode ;

    private final String errorMsg ;

    public static TemuKuajingmaihuoException build(Integer code, String msg, Integer errorCode, String errorMsg){
        return new TemuKuajingmaihuoException(code, msg, errorCode, errorMsg) ;
    }

    private TemuKuajingmaihuoException(Integer code, String msg, Integer errorCode, String errorMsg){
        super(code,msg) ;
        this.errorCode = errorCode ;
        this.errorMsg = errorMsg ;
    }

}