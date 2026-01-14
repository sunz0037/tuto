package com.example.szc1.service;

import com.example.szc1.entity.WechatUser;

/**
 * 微信用户服务接口
 */
public interface WechatUserService {
    
    /**
     * 根据OpenID获取微信用户信息
     * @param openid 微信用户唯一标识
     * @return 微信用户信息
     */
    WechatUser getByOpenid(String openid);
    
    /**
     * 保存或更新微信用户信息
     * @param wechatUser 微信用户信息
     * @return 保存后的微信用户信息
     */
    WechatUser saveOrUpdate(WechatUser wechatUser);
    
    /**
     * 检查微信用户是否存在
     * @param openid 微信用户唯一标识
     * @return 是否存在
     */
    boolean existsByOpenid(String openid);
    
    /**
     * 根据UnionID获取微信用户信息
     * @param unionid 同一用户在不同小程序/公众号下的唯一标识
     * @return 微信用户信息
     */
    WechatUser getByUnionid(String unionid);
}