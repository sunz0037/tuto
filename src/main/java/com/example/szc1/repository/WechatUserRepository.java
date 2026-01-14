package com.example.szc1.repository;

import com.example.szc1.entity.WechatUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 微信用户数据访问接口
 */
@Repository
public interface WechatUserRepository extends JpaRepository<WechatUser, Long> {
    
    /**
     * 根据OpenID查找微信用户
     * @param openid 微信用户唯一标识
     * @return 微信用户信息
     */
    Optional<WechatUser> findByOpenid(String openid);
    
    /**
     * 根据UnionID查找微信用户
     * @param unionid 同一用户在不同小程序/公众号下的唯一标识
     * @return 微信用户信息
     */
    Optional<WechatUser> findByUnionid(String unionid);
    
    /**
     * 检查OpenID是否存在
     * @param openid 微信用户唯一标识
     * @return 是否存在
     */
    boolean existsByOpenid(String openid);
}