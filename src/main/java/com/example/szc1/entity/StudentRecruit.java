package com.example.szc1.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * 教师/学生发布的寻找学生信息实体类
 */
@Entity
@Table(name = "student_recruits")
public class StudentRecruit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // 关联的微信用户
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "wechat_user_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private WechatUser wechatUser;
    
    // 教师性别
    @NotBlank(message = "教师性别不能为空")
    @Column(length = 20, nullable = false)
    private String teacherGender;
    
    // 擅长授课科目
    @NotBlank(message = "擅长授课科目不能为空")
    @Column(length = 100, nullable = false)
    private String goodSubjects;
    
    // 教师学历
    @NotBlank(message = "教师学历不能为空")
    @Column(length = 50, nullable = false)
    private String teacherEducation;
    
    // 授课形式
    @NotBlank(message = "授课形式不能为空")
    @Column(length = 50, nullable = false)
    private String teachingFormat;
    
    // 授课时间
    @NotBlank(message = "授课时间不能为空")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String teachingTime;
    
    // 授课区域
    @NotBlank(message = "授课区域不能为空")
    @Column(length = 200, nullable = false)
    private String teachingArea;
    
    // 薪资标准
    @NotBlank(message = "薪资标准不能为空")
    @Column(length = 50, nullable = false)
    private String salaryRange;
    
    // 结算方式
    @NotBlank(message = "结算方式不能为空")
    @Column(length = 50, nullable = false)
    private String paymentMethod;
    
    // 个人简介
    @NotBlank(message = "个人简介不能为空")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String introduction;
    
    // 联系人称呼
    @NotBlank(message = "联系人称呼不能为空")
    @Column(length = 50, nullable = false)
    private String contactName;
    
    // 联系手机
    @NotBlank(message = "联系手机不能为空")
    @Column(length = 20, nullable = false)
    private String contactPhone;
    
    // 联系微信
    @NotBlank(message = "联系微信不能为空")
    @Column(length = 50, nullable = false)
    private String contactWechat;
    
    // 教师学校
    @NotBlank(message = "教师学校不能为空")
    @Column(length = 100, nullable = false)
    private String teacherSchool;
    
    // 教师专业
    @NotBlank(message = "教师专业不能为空")
    @Column(length = 100, nullable = false)
    private String teacherMajor;
    
    // 其他补充
    @Column(columnDefinition = "TEXT")
    private String remark;
    
    // 发布时间
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    // 更新时间
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    // 状态：0-草稿，1-发布中，2-已结束
  @NotNull(message = "状态不能为空")
  @Column(nullable = false, columnDefinition = "int default 1")
  private Integer status = 1;
  
  // 逻辑删除标识：false-未删除，true-已删除
  @Column(nullable = false, columnDefinition = "bit default 0")
  private Boolean deleted = false;
  
  @PrePersist
  protected void onCreate() {
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
  }
  
  @PreUpdate
  protected void onUpdate() {
    updatedAt = LocalDateTime.now();
  }
  
  public Boolean getDeleted() {
    return deleted;
  }
  
  public void setDeleted(Boolean deleted) {
    this.deleted = deleted;
  }
    
    // 默认构造函数
    public StudentRecruit() {}
    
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
    
    public String getTeacherGender() {
        return teacherGender;
    }
    
    public void setTeacherGender(String teacherGender) {
        this.teacherGender = teacherGender;
    }
    
    public String getGoodSubjects() {
        return goodSubjects;
    }
    
    public void setGoodSubjects(String goodSubjects) {
        this.goodSubjects = goodSubjects;
    }
    
    public String getTeacherEducation() {
        return teacherEducation;
    }
    
    public void setTeacherEducation(String teacherEducation) {
        this.teacherEducation = teacherEducation;
    }
    
    public String getTeachingFormat() {
        return teachingFormat;
    }
    
    public void setTeachingFormat(String teachingFormat) {
        this.teachingFormat = teachingFormat;
    }
    
    public String getTeachingTime() {
        return teachingTime;
    }
    
    public void setTeachingTime(String teachingTime) {
        this.teachingTime = teachingTime;
    }
    
    public String getTeachingArea() {
        return teachingArea;
    }
    
    public void setTeachingArea(String teachingArea) {
        this.teachingArea = teachingArea;
    }
    
    public String getSalaryRange() {
        return salaryRange;
    }
    
    public void setSalaryRange(String salaryRange) {
        this.salaryRange = salaryRange;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public String getIntroduction() {
        return introduction;
    }
    
    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }
    
    public String getContactName() {
        return contactName;
    }
    
    public void setContactName(String contactName) {
        this.contactName = contactName;
    }
    
    public String getContactPhone() {
        return contactPhone;
    }
    
    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }
    
    public String getContactWechat() {
        return contactWechat;
    }
    
    public void setContactWechat(String contactWechat) {
        this.contactWechat = contactWechat;
    }
    
    public String getTeacherSchool() {
        return teacherSchool;
    }
    
    public void setTeacherSchool(String teacherSchool) {
        this.teacherSchool = teacherSchool;
    }
    
    public String getTeacherMajor() {
        return teacherMajor;
    }
    
    public void setTeacherMajor(String teacherMajor) {
        this.teacherMajor = teacherMajor;
    }
    
    public String getRemark() {
        return remark;
    }
    
    public void setRemark(String remark) {
        this.remark = remark;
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
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "StudentRecruit{" +
                "id=" + id +
                ", teacherGender='" + teacherGender + '\'' +
                ", goodSubjects='" + goodSubjects + '\'' +
                ", teachingArea='" + teachingArea + '\'' +
                ", salaryRange='" + salaryRange + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", teacherSchool='" + teacherSchool + '\'' +
                ", teacherMajor='" + teacherMajor + '\'' +
                ", status=" + status +
                '}';
    }
}