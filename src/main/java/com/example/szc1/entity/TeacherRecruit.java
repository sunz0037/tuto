package com.example.szc1.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * 家长发布的招聘教师信息实体类
 */
@Entity
@Table(name = "teacher_recruits")
public class TeacherRecruit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // 关联的微信用户
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "wechat_user_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private WechatUser wechatUser;
    
    // 学科
    @NotBlank(message = "学科不能为空")
    @Column(length = 50, nullable = false)
    private String subject;
    
    // 授课对象
    @NotBlank(message = "授课对象不能为空")
    @Column(length = 100, nullable = false)
    private String studentTarget;
    
    // 学习目标
    @NotBlank(message = "学习目标不能为空")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String learningGoal;
    
    // 教师学历要求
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
    
    // 授课地点
    @NotBlank(message = "授课地点不能为空")
    @Column(length = 200, nullable = false)
    private String teachingLocation;
    
    // 薪资标准
    @NotBlank(message = "薪资标准不能为空")
    @Column(length = 50, nullable = false)
    private String salaryRange;
    
    // 结算方式
    @NotBlank(message = "结算方式不能为空")
    @Column(length = 50, nullable = false)
    private String paymentMethod;
    
    // 联系人称呼
    @NotBlank(message = "联系人称呼不能为空")
    @Column(length = 50, nullable = false)
    private String contactName;
    
    // 联系手机
    @NotBlank(message = "联系手机不能为空")
    @Column(length = 20, nullable = false)
    private String contactPhone;
    
    // 联系微信
    @Column(length = 50)
    private String contactWechat;
    
    // 专业要求
    @NotBlank(message = "专业要求不能为空")
    @Column(length = 100, nullable = false)
    private String teacherMajor;
    
    // 性别要求
    @NotBlank(message = "性别要求不能为空")
    @Column(length = 20, nullable = false)
    private String teacherGender;
    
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
    public TeacherRecruit() {}
    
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
    
    public String getSubject() {
        return subject;
    }
    
    public void setSubject(String subject) {
        this.subject = subject;
    }
    
    public String getStudentTarget() {
        return studentTarget;
    }
    
    public void setStudentTarget(String studentTarget) {
        this.studentTarget = studentTarget;
    }
    
    public String getLearningGoal() {
        return learningGoal;
    }
    
    public void setLearningGoal(String learningGoal) {
        this.learningGoal = learningGoal;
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
    
    public String getTeachingLocation() {
        return teachingLocation;
    }
    
    public void setTeachingLocation(String teachingLocation) {
        this.teachingLocation = teachingLocation;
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
    
    public String getTeacherMajor() {
        return teacherMajor;
    }
    
    public void setTeacherMajor(String teacherMajor) {
        this.teacherMajor = teacherMajor;
    }
    
    public String getTeacherGender() {
        return teacherGender;
    }
    
    public void setTeacherGender(String teacherGender) {
        this.teacherGender = teacherGender;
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
        return "TeacherRecruit{" +
                "id=" + id +
                ", subject='" + subject + '\'' +
                ", studentTarget='" + studentTarget + '\'' +
                ", teacherEducation='" + teacherEducation + '\'' +
                ", teacherMajor='" + teacherMajor + '\'' +
                ", teacherGender='" + teacherGender + '\'' +
                ", teachingFormat='" + teachingFormat + '\'' +
                ", teachingLocation='" + teachingLocation + '\'' +
                ", salaryRange='" + salaryRange + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", status=" + status +
                '}';
    }
}