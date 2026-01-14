package com.example.szc1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * 收藏实体类
 * 用于记录用户收藏的招聘信息
 */
@Entity
@Table(name = "favorites", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"wechat_user_id", "recruit_id", "recruit_type"}))
public class Favorite {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // 微信用户ID
    @NotNull(message = "微信用户ID不能为空")
    @Column(name = "wechat_user_id", nullable = false)
    private Long wechatUserId;
    
    // 招聘信息ID
    @NotNull(message = "招聘信息ID不能为空")
    @Column(name = "recruit_id", nullable = false)
    private Long recruitId;
    
    // 招聘信息类型：teacher-教师招聘，student-学生招聘
    @Column(name = "recruit_type", length = 20, nullable = false)
    private String recruitType;
    
    // 创建时间
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // 更新时间
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getWechatUserId() {
        return wechatUserId;
    }
    
    public void setWechatUserId(Long wechatUserId) {
        this.wechatUserId = wechatUserId;
    }
    
    public Long getRecruitId() {
        return recruitId;
    }
    
    public void setRecruitId(Long recruitId) {
        this.recruitId = recruitId;
    }
    
    public String getRecruitType() {
        return recruitType;
    }
    
    public void setRecruitType(String recruitType) {
        this.recruitType = recruitType;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
