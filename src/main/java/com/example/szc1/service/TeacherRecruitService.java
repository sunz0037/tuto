package com.example.szc1.service;

import com.example.szc1.entity.TeacherRecruit;

import java.util.List;

/**
 * 教师招聘信息服务接口
 */
public interface TeacherRecruitService {
    
    /**
     * 保存或更新教师招聘信息
     * @param teacherRecruit 教师招聘信息
     * @return 保存后的教师招聘信息
     */
    TeacherRecruit saveOrUpdate(TeacherRecruit teacherRecruit);
    
    /**
     * 根据ID获取教师招聘信息
     * @param id 教师招聘信息ID
     * @return 教师招聘信息
     */
    TeacherRecruit getById(Long id);
    
    /**
     * 根据ID删除教师招聘信息
     * @param id 教师招聘信息ID
     */
    void deleteById(Long id);
    
    /**
     * 根据微信用户ID获取教师招聘信息列表
     * @param wechatUserId 微信用户ID
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> getByWechatUserId(Long wechatUserId);
    
    /**
     * 获取所有发布中的教师招聘信息
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> getAllPublished();
    
    /**
     * 根据学科获取发布中的教师招聘信息
     * @param subject 学科
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> getBySubject(String subject);
    
    /**
     * 更新教师招聘信息状态
     * @param id 教师招聘信息ID
     * @param status 新状态：0-草稿，1-发布中，2-已结束
     * @return 更新后的教师招聘信息
     */
    TeacherRecruit updateStatus(Long id, Integer status);
    
    /**
     * 根据微信用户ID获取草稿列表
     * @param wechatUserId 微信用户ID
     * @return 草稿列表
     */
    List<TeacherRecruit> getDraftsByWechatUserId(Long wechatUserId);
}