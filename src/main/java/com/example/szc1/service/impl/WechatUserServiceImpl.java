package com.example.szc1.service.impl;

import com.example.szc1.entity.WechatUser;
import com.example.szc1.repository.WechatUserRepository;
import com.example.szc1.service.WechatUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 微信用户服务实现类
 */
@Service
public class WechatUserServiceImpl implements WechatUserService {
    
    private final WechatUserRepository wechatUserRepository;
    
    @Autowired
    public WechatUserServiceImpl(WechatUserRepository wechatUserRepository) {
        this.wechatUserRepository = wechatUserRepository;
    }
    
    @Override
    public WechatUser getByOpenid(String openid) {
        return wechatUserRepository.findByOpenid(openid)
                .orElse(null);
    }
    
    @Override
    public WechatUser saveOrUpdate(WechatUser wechatUser) {
        return wechatUserRepository.save(wechatUser);
    }
    
    @Override
    public boolean existsByOpenid(String openid) {
        return wechatUserRepository.existsByOpenid(openid);
    }
    
    @Override
    public WechatUser getByUnionid(String unionid) {
        return wechatUserRepository.findByUnionid(unionid)
                .orElse(null);
    }
}