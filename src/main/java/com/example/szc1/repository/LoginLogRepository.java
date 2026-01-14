package com.example.szc1.repository;

import com.example.szc1.entity.LoginLog;
import com.example.szc1.entity.WechatUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 登录日志Repository接口
 */
@Repository
public interface LoginLogRepository extends JpaRepository<LoginLog, Long> {
    
    /**
     * 根据微信用户查找登录日志列表
     * @param wechatUser 微信用户
     * @return 登录日志列表
     */
    List<LoginLog> findByWechatUserOrderByLoginTimeDesc(WechatUser wechatUser);
    
    /**
     * 根据微信用户ID查找登录日志列表
     * @param wechatUserId 微信用户ID
     * @return 登录日志列表
     */
    @Query("SELECT l FROM LoginLog l WHERE l.wechatUser.id = :wechatUserId ORDER BY l.loginTime DESC")
    List<LoginLog> findByWechatUserIdOrderByLoginTimeDesc(@Param("wechatUserId") Long wechatUserId);
    
    /**
     * 根据时间范围查找登录日志
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 登录日志列表
     */
    List<LoginLog> findByLoginTimeBetweenOrderByLoginTimeDesc(LocalDateTime startTime, LocalDateTime endTime);
    
    /**
     * 统计用户的登录次数
     * @param wechatUserId 微信用户ID
     * @return 登录次数
     */
    @Query("SELECT COUNT(l) FROM LoginLog l WHERE l.wechatUser.id = :wechatUserId")
    Long countByWechatUserId(@Param("wechatUserId") Long wechatUserId);
}

