package com.example.szc1.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 用户登录日志实体类
 */
@Entity
@Table(name = "login_logs")
public class LoginLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // 关联的微信用户
    @ManyToOne
    @JoinColumn(name = "wechat_user_id", nullable = false)
    private WechatUser wechatUser;
    
    // 登录时间
    @Column(name = "login_time", nullable = false)
    private LocalDateTime loginTime;
    
    // 登录IP地址
    @Column(name = "ip_address", length = 50)
    private String ipAddress;
    
    // 登录设备信息
    @Column(name = "user_agent", length = 500)
    private String userAgent;
    
    // 登录状态：0-失败，1-成功
    @Column(nullable = false, columnDefinition = "int default 1")
    private Integer status = 1;
    
    // 备注信息
    @Column(length = 200)
    private String remark;
    
    @PrePersist
    protected void onCreate() {
        if (loginTime == null) {
            loginTime = LocalDateTime.now();
        }
    }
    
    // 默认构造函数
    public LoginLog() {}
    
    // 带参数构造函数
    public LoginLog(WechatUser wechatUser, LocalDateTime loginTime) {
        this.wechatUser = wechatUser;
        this.loginTime = loginTime;
        this.status = 1;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public WechatUser getWechatUser() {
        return wechatUser;
    }
    
    public void setWechatUser(WechatUser wechatUser) {
        this.wechatUser = wechatUser;
    }
    
    public LocalDateTime getLoginTime() {
        return loginTime;
    }
    
    public void setLoginTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    public String getUserAgent() {
        return userAgent;
    }
    
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public String getRemark() {
        return remark;
    }
    
    public void setRemark(String remark) {
        this.remark = remark;
    }
    
    @Override
    public String toString() {
        return "LoginLog{" +
                "id=" + id +
                ", wechatUser=" + (wechatUser != null ? wechatUser.getId() : null) +
                ", loginTime=" + loginTime +
                ", ipAddress='" + ipAddress + '\'' +
                ", status=" + status +
                '}';
    }
}

