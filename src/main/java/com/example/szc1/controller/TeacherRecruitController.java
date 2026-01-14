package com.example.szc1.controller;

import com.example.szc1.entity.TeacherRecruit;
import com.example.szc1.entity.WechatUser;
import com.example.szc1.service.TeacherRecruitService;
import com.example.szc1.service.WechatUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 教师招聘信息控制器
 */
@RestController
@RequestMapping("/api/teacher-recruits")
public class TeacherRecruitController {
    
    private final TeacherRecruitService teacherRecruitService;
    private final WechatUserService wechatUserService;
    
    @Autowired
    public TeacherRecruitController(TeacherRecruitService teacherRecruitService, WechatUserService wechatUserService) {
        this.teacherRecruitService = teacherRecruitService;
        this.wechatUserService = wechatUserService;
    }
    
    /**
     * 获取所有发布中的教师招聘信息
     * @return 教师招聘信息列表
     */
    @GetMapping
    public ResponseEntity<?> getAllPublishedTeacherRecruits() {
        try {
            List<TeacherRecruit> teacherRecruits = teacherRecruitService.getAllPublished();
            if (teacherRecruits == null) {
                teacherRecruits = new java.util.ArrayList<>();
            }
            return new ResponseEntity<>(teacherRecruits, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 获取教师招聘信息列表失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            System.err.println("错误堆栈: ");
            e.printStackTrace();
            return new ResponseEntity<>("获取教师招聘信息失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 根据ID获取教师招聘信息
     * @param id 教师招聘信息ID
     * @return 教师招聘信息
     */
    @GetMapping("/{id}")
    public ResponseEntity<TeacherRecruit> getTeacherRecruitById(@PathVariable Long id) {
        TeacherRecruit teacherRecruit = teacherRecruitService.getById(id);
        if (teacherRecruit != null) {
            return new ResponseEntity<>(teacherRecruit, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * 根据微信用户ID获取教师招聘信息列表（只返回已发布的，不包含草稿）
     * @param wechatUserId 微信用户ID
     * @return 教师招聘信息列表
     */
    @GetMapping("/user/{wechatUserId}")
    public ResponseEntity<?> getTeacherRecruitsByWechatUserId(@PathVariable Long wechatUserId) {
        try {
            System.out.println("========== 获取用户的教师招聘信息列表 ==========");
            System.out.println("微信用户ID: " + wechatUserId);
            
            // 获取该用户的所有记录（包括草稿和已发布的）
            List<TeacherRecruit> allRecruits = teacherRecruitService.getByWechatUserId(wechatUserId);
            
            // 只返回已发布的记录（status=1），过滤掉草稿（status=0）和已结束的（status=2）
            List<TeacherRecruit> publishedRecruits = allRecruits.stream()
                    .filter(recruit -> recruit.getStatus() != null && recruit.getStatus() == 1)
                    .sorted((a, b) -> {
                        // 按创建时间倒序排序
                        if (a.getCreatedAt() != null && b.getCreatedAt() != null) {
                            return b.getCreatedAt().compareTo(a.getCreatedAt());
                        }
                        return 0;
                    })
                    .collect(Collectors.toList());
            
            System.out.println("========== 获取用户的教师招聘信息列表成功 ==========");
            System.out.println("总记录数: " + allRecruits.size());
            System.out.println("已发布记录数: " + publishedRecruits.size());
            
            return new ResponseEntity<>(publishedRecruits != null ? publishedRecruits : new java.util.ArrayList<>(), HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 获取用户的教师招聘信息列表失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>("获取教师招聘信息失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 根据学科获取教师招聘信息列表
     * @param subject 学科
     * @return 教师招聘信息列表
     */
    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<TeacherRecruit>> getTeacherRecruitsBySubject(@PathVariable String subject) {
        List<TeacherRecruit> teacherRecruits = teacherRecruitService.getBySubject(subject);
        return new ResponseEntity<>(teacherRecruits, HttpStatus.OK);
    }
    
    /**
     * 获取当前用户的草稿列表
     * @param openid 微信用户openid（从请求头获取）
     * @return 草稿列表
     */
    @GetMapping("/drafts")
    public ResponseEntity<List<TeacherRecruit>> getDrafts(@RequestHeader(value = "openid", required = false) String openid) {
        if (openid == null || openid.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        
        // 根据openid查找微信用户
        WechatUser wechatUser = wechatUserService.getByOpenid(openid);
        if (wechatUser == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        List<TeacherRecruit> drafts = teacherRecruitService.getDraftsByWechatUserId(wechatUser.getId());
        return new ResponseEntity<>(drafts, HttpStatus.OK);
    }
    
    /**
     * 保存或更新教师招聘信息
     * @param teacherRecruit 教师招聘信息
     * @return 保存后的教师招聘信息
     */
    @PostMapping(produces = "application/json; charset=UTF-8", consumes = "application/json; charset=UTF-8")
    public ResponseEntity<TeacherRecruit> saveOrUpdateTeacherRecruit(@RequestBody TeacherRecruit teacherRecruit) {
        try {
            // 打印请求详情
            System.out.println("========== 收到教师招聘信息请求 ==========");
            System.out.println("状态：" + teacherRecruit.getStatus() + " (0-草稿, 1-发布中)");
            System.out.println("学科：" + teacherRecruit.getSubject());
            System.out.println("授课对象：" + teacherRecruit.getStudentTarget());
            System.out.println("学习目标：" + teacherRecruit.getLearningGoal());
            System.out.println("教师学历：" + teacherRecruit.getTeacherEducation());
            System.out.println("授课形式：" + teacherRecruit.getTeachingFormat());
            System.out.println("授课时间：" + teacherRecruit.getTeachingTime());
            System.out.println("授课地点：" + teacherRecruit.getTeachingLocation());
            System.out.println("薪资范围：" + teacherRecruit.getSalaryRange());
            System.out.println("结算方式：" + teacherRecruit.getPaymentMethod());
            System.out.println("联系人：" + teacherRecruit.getContactName());
            System.out.println("联系电话：" + teacherRecruit.getContactPhone());
            System.out.println("联系微信：" + teacherRecruit.getContactWechat());
            System.out.println("备注：" + teacherRecruit.getRemark());
            
            // 确保关联的微信用户存在
            String openid = null;
            if (teacherRecruit.getWechatUser() != null) {
                openid = teacherRecruit.getWechatUser().getOpenid();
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
            teacherRecruit.setWechatUser(wechatUser);
            System.out.println("设置关联的微信用户：" + wechatUser.getId());
            
            // 设置默认状态
            if (teacherRecruit.getStatus() == null) {
                System.out.println("设置默认状态：1-发布中");
                teacherRecruit.setStatus(1); // 1-发布中
            }
            
            // 如果是草稿（status = 0），允许字段为空，使用默认值
            boolean isDraft = teacherRecruit.getStatus() != null && teacherRecruit.getStatus() == 0;
            if (isDraft) {
                System.out.println("========== 保存草稿模式，允许字段为空 ==========");
                // 为必填字段设置默认值，避免验证失败
                if (teacherRecruit.getSubject() == null || teacherRecruit.getSubject().isEmpty()) {
                    teacherRecruit.setSubject("待填写");
                }
                if (teacherRecruit.getStudentTarget() == null || teacherRecruit.getStudentTarget().isEmpty()) {
                    teacherRecruit.setStudentTarget("待填写");
                }
                if (teacherRecruit.getLearningGoal() == null || teacherRecruit.getLearningGoal().isEmpty()) {
                    teacherRecruit.setLearningGoal("待填写");
                }
                if (teacherRecruit.getTeacherEducation() == null || teacherRecruit.getTeacherEducation().isEmpty()) {
                    teacherRecruit.setTeacherEducation("待填写");
                }
                if (teacherRecruit.getTeachingFormat() == null || teacherRecruit.getTeachingFormat().isEmpty()) {
                    teacherRecruit.setTeachingFormat("待填写");
                }
                if (teacherRecruit.getTeachingTime() == null || teacherRecruit.getTeachingTime().isEmpty()) {
                    teacherRecruit.setTeachingTime("待填写");
                }
                if (teacherRecruit.getTeachingLocation() == null || teacherRecruit.getTeachingLocation().isEmpty()) {
                    teacherRecruit.setTeachingLocation("待填写");
                }
                if (teacherRecruit.getSalaryRange() == null || teacherRecruit.getSalaryRange().isEmpty()) {
                    teacherRecruit.setSalaryRange("待填写");
                }
                if (teacherRecruit.getPaymentMethod() == null || teacherRecruit.getPaymentMethod().isEmpty()) {
                    teacherRecruit.setPaymentMethod("待填写");
                }
                if (teacherRecruit.getContactName() == null || teacherRecruit.getContactName().isEmpty()) {
                    teacherRecruit.setContactName("待填写");
                }
                if (teacherRecruit.getContactPhone() == null || teacherRecruit.getContactPhone().isEmpty()) {
                    teacherRecruit.setContactPhone("待填写");
                }
                if (teacherRecruit.getTeacherMajor() == null || teacherRecruit.getTeacherMajor().isEmpty()) {
                    teacherRecruit.setTeacherMajor("待填写");
                }
                if (teacherRecruit.getTeacherGender() == null || teacherRecruit.getTeacherGender().isEmpty()) {
                    teacherRecruit.setTeacherGender("不限");
                }
            }
            
            System.out.println("准备保存教师招聘信息...");
            // 保存教师招聘信息
            TeacherRecruit savedTeacherRecruit = teacherRecruitService.saveOrUpdate(teacherRecruit);
            System.out.println("========== 教师招聘信息保存成功 ==========");
            System.out.println("ID：" + savedTeacherRecruit.getId());
            System.out.println("状态：" + savedTeacherRecruit.getStatus());
            
            return new ResponseEntity<>(savedTeacherRecruit, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 保存教师招聘信息失败 ==========");
            System.err.println("错误信息：" + e.getMessage());
            System.err.println("错误堆栈：");
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 根据ID删除教师招聘信息
     * @param id 教师招聘信息ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacherRecruitById(@PathVariable Long id) {
        teacherRecruitService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    /**
     * 更新教师招聘信息（用于更新草稿等）
     * @param id 教师招聘信息ID
     * @param teacherRecruit 教师招聘信息
     * @return 更新后的教师招聘信息
     */
    @PutMapping(value = "/{id}", produces = "application/json; charset=UTF-8", consumes = "application/json; charset=UTF-8")
    public ResponseEntity<TeacherRecruit> updateTeacherRecruit(@PathVariable Long id, @RequestBody TeacherRecruit teacherRecruit) {
        try {
            // 检查记录是否存在
            TeacherRecruit existing = teacherRecruitService.getById(id);
            if (existing == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            // 设置ID，确保更新的是正确的记录
            teacherRecruit.setId(id);
            
            // 保留原有的微信用户关联
            if (teacherRecruit.getWechatUser() == null && existing.getWechatUser() != null) {
                teacherRecruit.setWechatUser(existing.getWechatUser());
            }
            
            // 如果status为null，保持原状态
            if (teacherRecruit.getStatus() == null && existing.getStatus() != null) {
                teacherRecruit.setStatus(existing.getStatus());
            }
            
            // 如果是草稿（status = 0），允许字段为空，合并现有数据
            boolean isDraft = teacherRecruit.getStatus() != null && teacherRecruit.getStatus() == 0;
            if (isDraft) {
                System.out.println("========== 更新草稿模式，合并现有数据 ==========");
                // 如果新数据为空，使用现有数据
                if ((teacherRecruit.getSubject() == null || teacherRecruit.getSubject().isEmpty()) && existing.getSubject() != null) {
                    teacherRecruit.setSubject(existing.getSubject());
                } else if (teacherRecruit.getSubject() == null || teacherRecruit.getSubject().isEmpty()) {
                    teacherRecruit.setSubject("待填写");
                }
                if ((teacherRecruit.getStudentTarget() == null || teacherRecruit.getStudentTarget().isEmpty()) && existing.getStudentTarget() != null) {
                    teacherRecruit.setStudentTarget(existing.getStudentTarget());
                } else if (teacherRecruit.getStudentTarget() == null || teacherRecruit.getStudentTarget().isEmpty()) {
                    teacherRecruit.setStudentTarget("待填写");
                }
                // 类似处理其他字段...
                if ((teacherRecruit.getLearningGoal() == null || teacherRecruit.getLearningGoal().isEmpty()) && existing.getLearningGoal() != null) {
                    teacherRecruit.setLearningGoal(existing.getLearningGoal());
                } else if (teacherRecruit.getLearningGoal() == null || teacherRecruit.getLearningGoal().isEmpty()) {
                    teacherRecruit.setLearningGoal("待填写");
                }
                if ((teacherRecruit.getTeacherEducation() == null || teacherRecruit.getTeacherEducation().isEmpty()) && existing.getTeacherEducation() != null) {
                    teacherRecruit.setTeacherEducation(existing.getTeacherEducation());
                } else if (teacherRecruit.getTeacherEducation() == null || teacherRecruit.getTeacherEducation().isEmpty()) {
                    teacherRecruit.setTeacherEducation("待填写");
                }
                if ((teacherRecruit.getTeachingFormat() == null || teacherRecruit.getTeachingFormat().isEmpty()) && existing.getTeachingFormat() != null) {
                    teacherRecruit.setTeachingFormat(existing.getTeachingFormat());
                } else if (teacherRecruit.getTeachingFormat() == null || teacherRecruit.getTeachingFormat().isEmpty()) {
                    teacherRecruit.setTeachingFormat("待填写");
                }
                if ((teacherRecruit.getTeachingTime() == null || teacherRecruit.getTeachingTime().isEmpty()) && existing.getTeachingTime() != null) {
                    teacherRecruit.setTeachingTime(existing.getTeachingTime());
                } else if (teacherRecruit.getTeachingTime() == null || teacherRecruit.getTeachingTime().isEmpty()) {
                    teacherRecruit.setTeachingTime("待填写");
                }
                if ((teacherRecruit.getTeachingLocation() == null || teacherRecruit.getTeachingLocation().isEmpty()) && existing.getTeachingLocation() != null) {
                    teacherRecruit.setTeachingLocation(existing.getTeachingLocation());
                } else if (teacherRecruit.getTeachingLocation() == null || teacherRecruit.getTeachingLocation().isEmpty()) {
                    teacherRecruit.setTeachingLocation("待填写");
                }
                if ((teacherRecruit.getSalaryRange() == null || teacherRecruit.getSalaryRange().isEmpty()) && existing.getSalaryRange() != null) {
                    teacherRecruit.setSalaryRange(existing.getSalaryRange());
                } else if (teacherRecruit.getSalaryRange() == null || teacherRecruit.getSalaryRange().isEmpty()) {
                    teacherRecruit.setSalaryRange("待填写");
                }
                if ((teacherRecruit.getPaymentMethod() == null || teacherRecruit.getPaymentMethod().isEmpty()) && existing.getPaymentMethod() != null) {
                    teacherRecruit.setPaymentMethod(existing.getPaymentMethod());
                } else if (teacherRecruit.getPaymentMethod() == null || teacherRecruit.getPaymentMethod().isEmpty()) {
                    teacherRecruit.setPaymentMethod("待填写");
                }
                if ((teacherRecruit.getContactName() == null || teacherRecruit.getContactName().isEmpty()) && existing.getContactName() != null) {
                    teacherRecruit.setContactName(existing.getContactName());
                } else if (teacherRecruit.getContactName() == null || teacherRecruit.getContactName().isEmpty()) {
                    teacherRecruit.setContactName("待填写");
                }
                if ((teacherRecruit.getContactPhone() == null || teacherRecruit.getContactPhone().isEmpty()) && existing.getContactPhone() != null) {
                    teacherRecruit.setContactPhone(existing.getContactPhone());
                } else if (teacherRecruit.getContactPhone() == null || teacherRecruit.getContactPhone().isEmpty()) {
                    teacherRecruit.setContactPhone("待填写");
                }
                if ((teacherRecruit.getTeacherMajor() == null || teacherRecruit.getTeacherMajor().isEmpty()) && existing.getTeacherMajor() != null) {
                    teacherRecruit.setTeacherMajor(existing.getTeacherMajor());
                } else if (teacherRecruit.getTeacherMajor() == null || teacherRecruit.getTeacherMajor().isEmpty()) {
                    teacherRecruit.setTeacherMajor("待填写");
                }
                if ((teacherRecruit.getTeacherGender() == null || teacherRecruit.getTeacherGender().isEmpty()) && existing.getTeacherGender() != null) {
                    teacherRecruit.setTeacherGender(existing.getTeacherGender());
                } else if (teacherRecruit.getTeacherGender() == null || teacherRecruit.getTeacherGender().isEmpty()) {
                    teacherRecruit.setTeacherGender("不限");
                }
            }
            
            System.out.println("准备更新教师招聘信息...");
            // 更新记录
            TeacherRecruit updated = teacherRecruitService.saveOrUpdate(teacherRecruit);
            System.out.println("========== 教师招聘信息更新成功 ==========");
            System.out.println("ID：" + updated.getId());
            System.out.println("状态：" + updated.getStatus());
            
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("更新教师招聘信息失败：" + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 更新教师招聘信息状态
     * @param id 教师招聘信息ID
     * @param status 新状态：0-草稿，1-发布中，2-已结束
     * @return 更新后的教师招聘信息
     */
    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<TeacherRecruit> updateTeacherRecruitStatus(@PathVariable Long id, @PathVariable Integer status) {
        TeacherRecruit teacherRecruit = teacherRecruitService.updateStatus(id, status);
        if (teacherRecruit != null) {
            return new ResponseEntity<>(teacherRecruit, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}