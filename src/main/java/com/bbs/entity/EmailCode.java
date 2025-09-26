package com.bbs.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 邮箱验证码
 * </p>
 *
 * @author splifix
 * @since 2025-09-25
 */
@TableName("email_code")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmailCode implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 邮箱
     */
    @TableId("email")
    private String email;

    /**
     * 编号
     */
    private String code;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 0:未使用  1:已使用
     */
    private Boolean status;
}
