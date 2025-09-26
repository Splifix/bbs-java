
package com.bbs.exception;

import com.bbs.enums.ErrorEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@EqualsAndHashCode(callSuper = true)
@Getter
@Data
public class AssertException extends RuntimeException {

    private Integer code ;

    private String msg ;

    public static AssertException build(Integer code,String msg){
        return new AssertException(code,msg) ;
    }

    public static AssertException build(ErrorEnum errorEnum) {
        return new AssertException(errorEnum) ;
    }

    public static AssertException build(String errorMsg){
        return new AssertException(ErrorEnum.COMMON_ERROR.getCode(),errorMsg) ;
    }

    protected AssertException(Integer code,String msg){
        super(msg);
        this.code = code ;
        this.msg = msg;
    }

    protected AssertException(ErrorEnum errorEnum) {
        super(errorEnum.getMsg());
        this.code = errorEnum.getCode() ;
        this.msg = errorEnum.getMsg();
    }

    public static AssertException build(ErrorEnum errorEnum,Object... args){
        return new AssertException(errorEnum.getCode(),String.format(errorEnum.getMsg(),args)) ;
    }

}