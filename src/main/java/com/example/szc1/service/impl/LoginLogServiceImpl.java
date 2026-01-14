package com.example.szc1.service.impl;

import com.example.szc1.entity.LoginLog;
import com.example.szc1.entity.WechatUser;
import com.example.szc1.repository.LoginLogRepository;
import com.example.szc1.service.LoginLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 登录日志服务实现类
 */
@Service
@Transactional
public class LoginLogServiceImpl implements LoginLogService {
    
    private final LoginLogRepository loginLogRepository;
    
    @Autowired
    public LoginLogServiceImpl(LoginLogRepository loginLogRepository) {
        this.loginLogRepository = loginLogRepository;
    }
    
    @Override
    public LoginLog logLogin(WechatUser wechatUser) {
        return logLogin(wechatUser, null, null);
    }
    
    @Override
    public LoginLog logLogin(WechatUser wechatUser, String ipAddress, String userAgent) {
        System.out.println("========== LoginLogServiceImpl.logLogin 开始 ==========");
        System.out.println("WechatUser ID: " + (wechatUser != null ? wechatUser.getId() : "null"));
        System.out.println("WechatUser OpenID: " + (wechatUser != null ? wechatUser.getOpenid() : "null"));
        
        if (wechatUser == null) {
            System.err.println("错误：WechatUser 为 null，无法创建登录日志");
            throw new IllegalArgumentException("WechatUser 不能为 null");
        }
        
        LoginLog loginLog = new LoginLog();
        loginLog.setWechatUser(wechatUser);
        loginLog.setLoginTime(LocalDateTime.now());
        loginLog.setIpAddress(ipAddress);
        loginLog.setUserAgent(userAgent);
        loginLog.setStatus(1); // 1-成功
        
        System.out.println("准备保存登录日志到数据库...");
        LoginLog savedLog = loginLogRepository.save(loginLog);
        System.out.println("登录日志保存成功，ID: " + savedLog.getId());
        System.out.println("========== LoginLogServiceImpl.logLogin 完成 ==========");
        
        return savedLog;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<LoginLog> getLoginLogsByWechatUserId(Long wechatUserId) {
        return loginLogRepository.findByWechatUserIdOrderByLoginTimeDesc(wechatUserId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long countLoginsByWechatUserId(Long wechatUserId) {
        return loginLogRepository.countByWechatUserId(wechatUserId);
    }
}

