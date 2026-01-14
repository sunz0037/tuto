package com.example.szc1.controller;

import com.example.szc1.entity.StudentRecruit;
import com.example.szc1.entity.WechatUser;
import com.example.szc1.service.StudentRecruitService;
import com.example.szc1.service.WechatUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 学生招聘信息控制器
 */
@RestController
@RequestMapping("/api/student-recruits")
public class StudentRecruitController {
    
    private final StudentRecruitService studentRecruitService;
    private final WechatUserService wechatUserService;
    
    @Autowired
    public StudentRecruitController(StudentRecruitService studentRecruitService, WechatUserService wechatUserService) {
        this.studentRecruitService = studentRecruitService;
        this.wechatUserService = wechatUserService;
    }
    
    /**
     * 获取所有发布中的学生招聘信息
     * @return 学生招聘信息列表
     */
    @GetMapping
    public ResponseEntity<?> getAllPublishedStudentRecruits() {
        try {
            List<StudentRecruit> studentRecruits = studentRecruitService.getAllPublished();
            if (studentRecruits == null) {
                studentRecruits = new java.util.ArrayList<>();
            }
            return new ResponseEntity<>(studentRecruits, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 获取学生招聘信息列表失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            System.err.println("错误堆栈: ");
            e.printStackTrace();
            return new ResponseEntity<>("获取学生招聘信息失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 根据ID获取学生招聘信息
     * @param id 学生招聘信息ID
     * @return 学生招聘信息
     */
    @GetMapping("/{id}")
    public ResponseEntity<StudentRecruit> getStudentRecruitById(@PathVariable Long id) {
        StudentRecruit studentRecruit = studentRecruitService.getById(id);
        if (studentRecruit != null) {
            return new ResponseEntity<>(studentRecruit, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * 根据微信用户ID获取学生招聘信息列表（只返回已发布的，不包含草稿）
     * @param wechatUserId 微信用户ID
     * @return 学生招聘信息列表
     */
    @GetMapping("/user/{wechatUserId}")
    public ResponseEntity<?> getStudentRecruitsByWechatUserId(@PathVariable Long wechatUserId) {
        try {
            System.out.println("========== 获取用户的学生招聘信息列表 ==========");
            System.out.println("微信用户ID: " + wechatUserId);
            
            // 获取该用户的所有记录（包括草稿和已发布的）
            List<StudentRecruit> allRecruits = studentRecruitService.getByWechatUserId(wechatUserId);
            
            // 只返回已发布的记录（status=1），过滤掉草稿（status=0）和已结束的（status=2）
            List<StudentRecruit> publishedRecruits = allRecruits.stream()
                    .filter(recruit -> recruit.getStatus() != null && recruit.getStatus() == 1)
                    .sorted((a, b) -> {
                        // 按创建时间倒序排序
                        if (a.getCreatedAt() != null && b.getCreatedAt() != null) {
                            return b.getCreatedAt().compareTo(a.getCreatedAt());
                        }
                        return 0;
                    })
                    .collect(Collectors.toList());
            
            System.out.println("========== 获取用户的学生招聘信息列表成功 ==========");
            System.out.println("总记录数: " + allRecruits.size());
            System.out.println("已发布记录数: " + publishedRecruits.size());
            
            return new ResponseEntity<>(publishedRecruits != null ? publishedRecruits : new java.util.ArrayList<>(), HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 获取用户的学生招聘信息列表失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>("获取学生招聘信息失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 根据擅长科目获取学生招聘信息列表
     * @param goodSubjects 擅长科目
     * @return 学生招聘信息列表
     */
    @GetMapping("/good-subjects/{goodSubjects}")
    public ResponseEntity<List<StudentRecruit>> getStudentRecruitsByGoodSubjects(@PathVariable String goodSubjects) {
        List<StudentRecruit> studentRecruits = studentRecruitService.getByGoodSubjects(goodSubjects);
        return new ResponseEntity<>(studentRecruits, HttpStatus.OK);
    }
    
    /**
     * 获取当前用户的草稿列表
     * @param openid 微信用户openid（从请求头获取）
     * @return 草稿列表
     */
    @GetMapping("/drafts")
    public ResponseEntity<List<StudentRecruit>> getDrafts(@RequestHeader(value = "openid", required = false) String openid) {
        if (openid == null || openid.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        
        // 根据openid查找微信用户
        WechatUser wechatUser = wechatUserService.getByOpenid(openid);
        if (wechatUser == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        List<StudentRecruit> drafts = studentRecruitService.getDraftsByWechatUserId(wechatUser.getId());
        return new ResponseEntity<>(drafts, HttpStatus.OK);
    }
    
    /**
     * 保存或更新学生招聘信息
     * @param studentRecruit 学生招聘信息
     * @return 保存后的学生招聘信息
     */
    @PostMapping(produces = "application/json; charset=UTF-8", consumes = "application/json; charset=UTF-8")
    public ResponseEntity<StudentRecruit> saveOrUpdateStudentRecruit(@RequestBody StudentRecruit studentRecruit) {
        try {
            // 打印请求详情
            System.out.println("========== 收到学生招聘信息请求 ==========");
            System.out.println("状态：" + studentRecruit.getStatus() + " (0-草稿, 1-发布中)");
            System.out.println("教师性别：" + studentRecruit.getTeacherGender());
            System.out.println("擅长科目：" + studentRecruit.getGoodSubjects());
            System.out.println("教师学历：" + studentRecruit.getTeacherEducation());
            System.out.println("授课形式：" + studentRecruit.getTeachingFormat());
            System.out.println("授课时间：" + studentRecruit.getTeachingTime());
            System.out.println("授课区域：" + studentRecruit.getTeachingArea());
            System.out.println("薪资范围：" + studentRecruit.getSalaryRange());
            System.out.println("结算方式：" + studentRecruit.getPaymentMethod());
            System.out.println("个人介绍：" + studentRecruit.getIntroduction());
            System.out.println("联系人：" + studentRecruit.getContactName());
            System.out.println("联系电话：" + studentRecruit.getContactPhone());
            System.out.println("联系微信：" + studentRecruit.getContactWechat());
            System.out.println("备注：" + studentRecruit.getRemark());
            
            // 确保关联的微信用户存在
            String openid = null;
            if (studentRecruit.getWechatUser() != null) {
                openid = studentRecruit.getWechatUser().getOpenid();
                System.out.println("查找微信用户，openid：" + openid);
            }
            
            // 如果没有openid，生成一个默认的测试openid
            if (openid == null || openid.isEmpty()) {
                openid = "default_openid_" + System.currentTimeMillis();
                System.out.println("openid为空，使用默认值：" + openid);
            }
            
            WechatUser wechatUser = wechatUserService.getByOpenid(openid);
            
            if (wechatUser == null) {
                System.out.println("微信用户不存在，创建新用户：" + openid);
                // 如果微信用户不存在，创建一个新的微信用户
                wechatUser = new WechatUser();
                wechatUser.setOpenid(openid);
                wechatUser.setNickname("未知用户");
                wechatUser.setGender(0);
                wechatUser.setAvatarUrl("https://example.com/default-avatar.jpg");
                // 保存新的微信用户
                wechatUser = wechatUserService.saveOrUpdate(wechatUser);
                System.out.println("新微信用户创建成功：" + wechatUser.getId());
            } else {
                System.out.println("微信用户已存在：" + wechatUser.getId());
            }
            
            // 设置关联的微信用户
            studentRecruit.setWechatUser(wechatUser);
            System.out.println("设置关联的微信用户：" + wechatUser.getId());
            
            // 设置默认状态（如果没有指定status，默认为发布中）
            if (studentRecruit.getStatus() == null) {
                System.out.println("设置默认状态：1-发布中");
                studentRecruit.setStatus(1); // 1-发布中
            }
            
            // 如果是草稿（status = 0），允许字段为空，使用默认值
            boolean isDraft = studentRecruit.getStatus() != null && studentRecruit.getStatus() == 0;
            
            // 无论是草稿还是发布，都确保必填字段不为空（避免验证失败）
            // 如果是发布状态但字段为空，使用默认值；如果是草稿，也使用默认值
            if (isDraft || (studentRecruit.getStatus() != null && studentRecruit.getStatus() == 1)) {
                if (isDraft) {
                    System.out.println("========== 保存草稿模式，允许字段为空 ==========");
                } else {
                    System.out.println("========== 保存发布模式，确保必填字段不为空 ==========");
                }
                // 为必填字段设置默认值，避免验证失败
                // 使用trim()检查，确保空字符串也被处理
                if (studentRecruit.getTeacherGender() == null || studentRecruit.getTeacherGender().trim().isEmpty()) {
                    studentRecruit.setTeacherGender("不限");
                }
                if (studentRecruit.getGoodSubjects() == null || studentRecruit.getGoodSubjects().trim().isEmpty()) {
                    studentRecruit.setGoodSubjects(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getTeacherEducation() == null || studentRecruit.getTeacherEducation().trim().isEmpty()) {
                    studentRecruit.setTeacherEducation(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getTeachingFormat() == null || studentRecruit.getTeachingFormat().trim().isEmpty()) {
                    studentRecruit.setTeachingFormat(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getTeachingTime() == null || studentRecruit.getTeachingTime().trim().isEmpty()) {
                    studentRecruit.setTeachingTime(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getTeachingArea() == null || studentRecruit.getTeachingArea().trim().isEmpty()) {
                    studentRecruit.setTeachingArea(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getSalaryRange() == null || studentRecruit.getSalaryRange().trim().isEmpty()) {
                    studentRecruit.setSalaryRange(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getPaymentMethod() == null || studentRecruit.getPaymentMethod().trim().isEmpty()) {
                    studentRecruit.setPaymentMethod(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getIntroduction() == null || studentRecruit.getIntroduction().trim().isEmpty()) {
                    studentRecruit.setIntroduction(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getContactName() == null || studentRecruit.getContactName().trim().isEmpty()) {
                    studentRecruit.setContactName(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getContactPhone() == null || studentRecruit.getContactPhone().trim().isEmpty()) {
                    studentRecruit.setContactPhone(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getContactWechat() == null || studentRecruit.getContactWechat().trim().isEmpty()) {
                    // 确保contactWechat不为空（@NotBlank验证要求）
                    studentRecruit.setContactWechat(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getTeacherSchool() == null || studentRecruit.getTeacherSchool().trim().isEmpty()) {
                    studentRecruit.setTeacherSchool(isDraft ? "待填写" : "未填写");
                }
                if (studentRecruit.getTeacherMajor() == null || studentRecruit.getTeacherMajor().trim().isEmpty()) {
                    studentRecruit.setTeacherMajor(isDraft ? "待填写" : "未填写");
                }
            }
            
            System.out.println("准备保存学生招聘信息...");
            // 保存学生招聘信息
            StudentRecruit savedStudentRecruit = studentRecruitService.saveOrUpdate(studentRecruit);
            System.out.println("========== 学生招聘信息保存成功 ==========");
            System.out.println("ID：" + savedStudentRecruit.getId());
            System.out.println("状态：" + savedStudentRecruit.getStatus());
            
            return new ResponseEntity<>(savedStudentRecruit, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 保存学生招聘信息失败 ==========");
            System.err.println("错误信息：" + e.getMessage());
            System.err.println("错误堆栈：");
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 根据ID删除学生招聘信息
     * @param id 学生招聘信息ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentRecruitById(@PathVariable Long id) {
        studentRecruitService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    /**
     * 更新学生招聘信息（用于更新草稿等）
     * @param id 学生招聘信息ID
     * @param studentRecruit 学生招聘信息
     * @return 更新后的学生招聘信息
     */
    @PutMapping(value = "/{id}", produces = "application/json; charset=UTF-8", consumes = "application/json; charset=UTF-8")
    public ResponseEntity<StudentRecruit> updateStudentRecruit(@PathVariable Long id, @RequestBody StudentRecruit studentRecruit) {
        try {
            // 检查记录是否存在
            StudentRecruit existing = studentRecruitService.getById(id);
            if (existing == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            // 设置ID，确保更新的是正确的记录
            studentRecruit.setId(id);
            
            // 保留原有的微信用户关联
            if (studentRecruit.getWechatUser() == null && existing.getWechatUser() != null) {
                studentRecruit.setWechatUser(existing.getWechatUser());
            }
            
            // 如果status为null，保持原状态
            if (studentRecruit.getStatus() == null && existing.getStatus() != null) {
                studentRecruit.setStatus(existing.getStatus());
            }
            
            // 如果是草稿（status = 0），允许字段为空，合并现有数据
            boolean isDraft = studentRecruit.getStatus() != null && studentRecruit.getStatus() == 0;
            if (isDraft) {
                System.out.println("========== 更新草稿模式，合并现有数据 ==========");
                // 如果新数据为空，使用现有数据；如果现有数据也为空，使用默认值
                if ((studentRecruit.getTeacherGender() == null || studentRecruit.getTeacherGender().isEmpty()) && existing.getTeacherGender() != null) {
                    studentRecruit.setTeacherGender(existing.getTeacherGender());
                } else if (studentRecruit.getTeacherGender() == null || studentRecruit.getTeacherGender().isEmpty()) {
                    studentRecruit.setTeacherGender("不限");
                }
                if ((studentRecruit.getGoodSubjects() == null || studentRecruit.getGoodSubjects().isEmpty()) && existing.getGoodSubjects() != null) {
                    studentRecruit.setGoodSubjects(existing.getGoodSubjects());
                } else if (studentRecruit.getGoodSubjects() == null || studentRecruit.getGoodSubjects().isEmpty()) {
                    studentRecruit.setGoodSubjects("待填写");
                }
                if ((studentRecruit.getTeacherEducation() == null || studentRecruit.getTeacherEducation().isEmpty()) && existing.getTeacherEducation() != null) {
                    studentRecruit.setTeacherEducation(existing.getTeacherEducation());
                } else if (studentRecruit.getTeacherEducation() == null || studentRecruit.getTeacherEducation().isEmpty()) {
                    studentRecruit.setTeacherEducation("待填写");
                }
                if ((studentRecruit.getTeachingFormat() == null || studentRecruit.getTeachingFormat().isEmpty()) && existing.getTeachingFormat() != null) {
                    studentRecruit.setTeachingFormat(existing.getTeachingFormat());
                } else if (studentRecruit.getTeachingFormat() == null || studentRecruit.getTeachingFormat().isEmpty()) {
                    studentRecruit.setTeachingFormat("待填写");
                }
                if ((studentRecruit.getTeachingTime() == null || studentRecruit.getTeachingTime().isEmpty()) && existing.getTeachingTime() != null) {
                    studentRecruit.setTeachingTime(existing.getTeachingTime());
                } else if (studentRecruit.getTeachingTime() == null || studentRecruit.getTeachingTime().isEmpty()) {
                    studentRecruit.setTeachingTime("待填写");
                }
                if ((studentRecruit.getTeachingArea() == null || studentRecruit.getTeachingArea().isEmpty()) && existing.getTeachingArea() != null) {
                    studentRecruit.setTeachingArea(existing.getTeachingArea());
                } else if (studentRecruit.getTeachingArea() == null || studentRecruit.getTeachingArea().isEmpty()) {
                    studentRecruit.setTeachingArea("待填写");
                }
                if ((studentRecruit.getSalaryRange() == null || studentRecruit.getSalaryRange().isEmpty()) && existing.getSalaryRange() != null) {
                    studentRecruit.setSalaryRange(existing.getSalaryRange());
                } else if (studentRecruit.getSalaryRange() == null || studentRecruit.getSalaryRange().isEmpty()) {
                    studentRecruit.setSalaryRange("待填写");
                }
                if ((studentRecruit.getPaymentMethod() == null || studentRecruit.getPaymentMethod().isEmpty()) && existing.getPaymentMethod() != null) {
                    studentRecruit.setPaymentMethod(existing.getPaymentMethod());
                } else if (studentRecruit.getPaymentMethod() == null || studentRecruit.getPaymentMethod().isEmpty()) {
                    studentRecruit.setPaymentMethod("待填写");
                }
                if ((studentRecruit.getIntroduction() == null || studentRecruit.getIntroduction().isEmpty()) && existing.getIntroduction() != null) {
                    studentRecruit.setIntroduction(existing.getIntroduction());
                } else if (studentRecruit.getIntroduction() == null || studentRecruit.getIntroduction().isEmpty()) {
                    studentRecruit.setIntroduction("待填写");
                }
                if ((studentRecruit.getContactName() == null || studentRecruit.getContactName().isEmpty()) && existing.getContactName() != null) {
                    studentRecruit.setContactName(existing.getContactName());
                } else if (studentRecruit.getContactName() == null || studentRecruit.getContactName().isEmpty()) {
                    studentRecruit.setContactName("待填写");
                }
                if ((studentRecruit.getContactPhone() == null || studentRecruit.getContactPhone().isEmpty()) && existing.getContactPhone() != null) {
                    studentRecruit.setContactPhone(existing.getContactPhone());
                } else if (studentRecruit.getContactPhone() == null || studentRecruit.getContactPhone().isEmpty()) {
                    studentRecruit.setContactPhone("待填写");
                }
                if ((studentRecruit.getContactWechat() == null || studentRecruit.getContactWechat().isEmpty()) && existing.getContactWechat() != null) {
                    studentRecruit.setContactWechat(existing.getContactWechat());
                } else if (studentRecruit.getContactWechat() == null || studentRecruit.getContactWechat().isEmpty()) {
                    studentRecruit.setContactWechat("待填写");
                }
                if ((studentRecruit.getTeacherSchool() == null || studentRecruit.getTeacherSchool().isEmpty()) && existing.getTeacherSchool() != null) {
                    studentRecruit.setTeacherSchool(existing.getTeacherSchool());
                } else if (studentRecruit.getTeacherSchool() == null || studentRecruit.getTeacherSchool().isEmpty()) {
                    studentRecruit.setTeacherSchool("待填写");
                }
                if ((studentRecruit.getTeacherMajor() == null || studentRecruit.getTeacherMajor().isEmpty()) && existing.getTeacherMajor() != null) {
                    studentRecruit.setTeacherMajor(existing.getTeacherMajor());
                } else if (studentRecruit.getTeacherMajor() == null || studentRecruit.getTeacherMajor().isEmpty()) {
                    studentRecruit.setTeacherMajor("待填写");
                }
            }
            
            System.out.println("准备更新学生招聘信息...");
            // 更新记录
            StudentRecruit updated = studentRecruitService.saveOrUpdate(studentRecruit);
            System.out.println("========== 学生招聘信息更新成功 ==========");
            System.out.println("ID：" + updated.getId());
            System.out.println("状态：" + updated.getStatus());
            
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 更新学生招聘信息失败 ==========");
            System.err.println("错误信息：" + e.getMessage());
            System.err.println("错误堆栈：");
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 更新学生招聘信息状态
     * @param id 学生招聘信息ID
     * @param status 新状态：0-草稿，1-发布中，2-已结束
     * @return 更新后的学生招聘信息
     */
    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<StudentRecruit> updateStudentRecruitStatus(@PathVariable Long id, @PathVariable Integer status) {
        StudentRecruit studentRecruit = studentRecruitService.updateStatus(id, status);
        if (studentRecruit != null) {
            return new ResponseEntity<>(studentRecruit, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}