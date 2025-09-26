package com.bbs.base;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class PageDataResponse<T> {
    private int code = 0;
    private String msg;
    //总记录数
    private long count ;
    private T data;

    public static final String SUCCESS_MSG = "操作成功";
    public static final String ERROR_MSG = "操作失败";

    /**
     * 返回成功数据
     *
     * @return 成功消息
     */
    public static <T> PageDataResponse<T> success(long count,T data)
    {
        return PageDataResponse.success(SUCCESS_MSG,count,data);
    }

    public static <T> PageDataResponse<T> success(String msg,long count,T data)
    {
        return new PageDataResponse<>(0,msg,count,data);
    }


    /**
     * 返回错误消息
     *
     */
    public static <T> PageDataResponse<T> error()
    {
        return PageDataResponse.error(ERROR_MSG);
    }

    /**
     * 返回错误消息
     *
     * @param msg 返回内容
     * @return 警告消息
     */
    public static <T> PageDataResponse<T> error(String msg)
    {
        return PageDataResponse.error(msg, null);
    }

    /**
     * 返回错误消息
     *
     * @param msg 返回内容
     * @param data 数据对象
     * @return 警告消息
     */
    public static <T> PageDataResponse<T> error(String msg, T data)
    {
        return new PageDataResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), msg,0, data);
    }
    

    /**
     * 返回错误消息
     * @author zhangyalin
     * @param msg 返回内容
     * @param code 响应编码
     * @return 警告消息
     */
    public static <T> PageDataResponse<T> error(int code, String msg)
    {
        return new PageDataResponse<>(code, msg, 0,null);
    }
}

