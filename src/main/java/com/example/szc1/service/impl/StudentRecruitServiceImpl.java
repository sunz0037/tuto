package com.example.szc1.service.impl;

import com.example.szc1.entity.StudentRecruit;
import com.example.szc1.repository.StudentRecruitRepository;
import com.example.szc1.service.StudentRecruitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学生招聘信息服务实现类
 */
@Service
public class StudentRecruitServiceImpl implements StudentRecruitService {
    
    private final StudentRecruitRepository studentRecruitRepository;
    
    @Autowired
    public StudentRecruitServiceImpl(StudentRecruitRepository studentRecruitRepository) {
        this.studentRecruitRepository = studentRecruitRepository;
    }
    
    @Override
    public StudentRecruit saveOrUpdate(StudentRecruit studentRecruit) {
        return studentRecruitRepository.save(studentRecruit);
    }
    
    @Override
    public StudentRecruit getById(Long id) {
        StudentRecruit recruit = studentRecruitRepository.findById(id).orElse(null);
        // 只返回未删除的记录
        return (recruit != null && !recruit.getDeleted()) ? recruit : null;
    }
    
    @Override
    public void deleteById(Long id) {
        // 逻辑删除：将deleted字段设置为true
        StudentRecruit recruit = studentRecruitRepository.findById(id).orElse(null);
        if (recruit != null) {
            recruit.setDeleted(true);
            studentRecruitRepository.save(recruit);
        }
    }
    
    @Override
    public List<StudentRecruit> getByWechatUserId(Long wechatUserId) {
        return studentRecruitRepository.findByWechatUserIdAndDeletedFalse(wechatUserId);
    }
    
    @Override
    public List<StudentRecruit> getAllPublished() {
        try {
            // 使用JOIN FETCH立即加载关联的微信用户对象，避免懒加载异常
            return studentRecruitRepository.findByStatusAndDeletedFalseWithWechatUser(1);
        } catch (Exception e) {
            System.err.println("========== 获取学生招聘信息列表失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            // 降级使用普通查询方法
            return studentRecruitRepository.findByStatusAndDeletedFalseOrderByCreatedAtDesc(1);
        }
    }
    
    @Override
    public List<StudentRecruit> getByGoodSubjects(String goodSubjects) {
        // 只返回未删除的记录
        List<StudentRecruit> allRecruits = studentRecruitRepository.findByGoodSubjectsAndStatus(goodSubjects, 1);
        return allRecruits.stream().filter(recruit -> !recruit.getDeleted()).toList();
    }
    
    @Override
    public StudentRecruit updateStatus(Long id, Integer status) {
        StudentRecruit studentRecruit = getById(id);
        if (studentRecruit != null) {
            studentRecruit.setStatus(status);
            return studentRecruitRepository.save(studentRecruit);
        }
        return null;
    }
    
    @Override
    public List<StudentRecruit> getDraftsByWechatUserId(Long wechatUserId) {
        // 获取状态为0（草稿）的记录
        return studentRecruitRepository.findByWechatUserIdAndStatusAndDeletedFalseOrderByCreatedAtDesc(wechatUserId, 0);
    }
}