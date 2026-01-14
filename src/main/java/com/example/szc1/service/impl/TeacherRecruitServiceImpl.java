package com.example.szc1.service.impl;

import com.example.szc1.entity.TeacherRecruit;
import com.example.szc1.repository.TeacherRecruitRepository;
import com.example.szc1.service.TeacherRecruitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 教师招聘信息服务实现类
 */
@Service
public class TeacherRecruitServiceImpl implements TeacherRecruitService {
    
    private final TeacherRecruitRepository teacherRecruitRepository;
    
    @Autowired
    public TeacherRecruitServiceImpl(TeacherRecruitRepository teacherRecruitRepository) {
        this.teacherRecruitRepository = teacherRecruitRepository;
    }
    
    @Override
    public TeacherRecruit saveOrUpdate(TeacherRecruit teacherRecruit) {
        return teacherRecruitRepository.save(teacherRecruit);
    }
    
    @Override
    public TeacherRecruit getById(Long id) {
        TeacherRecruit recruit = teacherRecruitRepository.findById(id).orElse(null);
        // 只返回未删除的记录
        return (recruit != null && !recruit.getDeleted()) ? recruit : null;
    }
    
    @Override
    public void deleteById(Long id) {
        // 逻辑删除：将deleted字段设置为true
        TeacherRecruit recruit = teacherRecruitRepository.findById(id).orElse(null);
        if (recruit != null) {
            recruit.setDeleted(true);
            teacherRecruitRepository.save(recruit);
        }
    }
    
    @Override
    public List<TeacherRecruit> getByWechatUserId(Long wechatUserId) {
        return teacherRecruitRepository.findByWechatUserIdAndDeletedFalse(wechatUserId);
    }
    
    @Override
    public List<TeacherRecruit> getAllPublished() {
        try {
            // 使用JOIN FETCH立即加载关联的微信用户对象，避免懒加载异常
            return teacherRecruitRepository.findByStatusAndDeletedFalseWithWechatUser(1);
        } catch (Exception e) {
            System.err.println("========== 获取教师招聘信息列表失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            // 降级使用普通查询方法
            return teacherRecruitRepository.findByStatusAndDeletedFalseOrderByCreatedAtDesc(1);
        }
    }
    
    @Override
    public List<TeacherRecruit> getBySubject(String subject) {
        // 只返回未删除的记录
        List<TeacherRecruit> allRecruits = teacherRecruitRepository.findBySubjectAndStatus(subject, 1);
        return allRecruits.stream().filter(recruit -> !recruit.getDeleted()).toList();
    }
    
    @Override
    public TeacherRecruit updateStatus(Long id, Integer status) {
        TeacherRecruit teacherRecruit = getById(id);
        if (teacherRecruit != null) {
            teacherRecruit.setStatus(status);
            return teacherRecruitRepository.save(teacherRecruit);
        }
        return null;
    }
    
    @Override
    public List<TeacherRecruit> getDraftsByWechatUserId(Long wechatUserId) {
        // 获取状态为0（草稿）的记录
        return teacherRecruitRepository.findByWechatUserIdAndStatusAndDeletedFalseOrderByCreatedAtDesc(wechatUserId, 0);
    }
}