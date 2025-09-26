package com.bbs.service.impl;

import com.bbs.entity.EmailCode;
import com.bbs.mapper.EmailCodeMapper;
import com.bbs.service.IEmailCodeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 邮箱验证码 服务实现类
 * </p>
 *
 * @author splifix
 * @since 2025-09-25
 */
@Service
public class EmailCodeServiceImpl extends ServiceImpl<EmailCodeMapper, EmailCode> implements IEmailCodeService {

}
