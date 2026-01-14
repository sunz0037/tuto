package com.example.szc1.service;

import com.example.szc1.entity.LoginLog;
import com.example.szc1.entity.WechatUser;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 登录日志服务接口
 */
public interface LoginLogService {
    
    /**
     * 记录用户登录日志
     * @param wechatUser 微信用户
     * @return 登录日志
     */
    LoginLog logLogin(WechatUser wechatUser);
    
    /**
     * 记录用户登录日志（带IP和UserAgent）
     * @param wechatUser 微信用户
     * @param ipAddress IP地址
     * @param userAgent UserAgent
     * @return 登录日志
     */
    LoginLog logLogin(WechatUser wechatUser, String ipAddress, String userAgent);
    
    /**
     * 根据微信用户ID获取登录日志列表
     * @param wechatUserId 微信用户ID
     * @return 登录日志列表
     */
    List<LoginLog> getLoginLogsByWechatUserId(Long wechatUserId);
    
    /**
     * 统计用户的登录次数
     * @param wechatUserId 微信用户ID
     * @return 登录次数
     */
    Long countLoginsByWechatUserId(Long wechatUserId);
}

