package com.example.szc1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * 联系请求实体类
 * 用于记录用户请求建立沟通的信息
 */
@Entity
@Table(name = "contact_requests")
public class ContactRequest {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // 招聘信息ID
    @NotNull(message = "招聘信息ID不能为空")
    @Column(name = "recruit_id", nullable = false)
    private Long recruitId;
    
    // 招聘信息类型：teacher-教师招聘，student-学生招聘
    @NotBlank(message = "招聘信息类型不能为空")
    @Column(name = "recruit_type", length = 20, nullable = false)
    private String recruitType;
    
    // 请求者的openid
    @NotBlank(message = "请求者openid不能为空")
    @Column(name = "requester_openid", length = 100, nullable = false)
    private String requesterOpenid;
    
    // 目标发布者的openid
    @NotBlank(message = "目标openid不能为空")
    @Column(name = "target_openid", length = 100, nullable = false)
    private String targetOpenid;
    
    // 请求状态：0-待处理，1-已同意，2-已拒绝
    @Column(name = "status", nullable = false)
    private Integer status = 0;
    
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
    
    public String getRequesterOpenid() {
        return requesterOpenid;
    }
    
    public void setRequesterOpenid(String requesterOpenid) {
        this.requesterOpenid = requesterOpenid;
    }
    
    public String getTargetOpenid() {
        return targetOpenid;
    }
    
    public void setTargetOpenid(String targetOpenid) {
        this.targetOpenid = targetOpenid;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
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

