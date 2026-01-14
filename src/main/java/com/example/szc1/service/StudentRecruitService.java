package com.example.szc1.service;

import com.example.szc1.entity.StudentRecruit;

import java.util.List;

/**
 * 学生招聘信息服务接口
 */
public interface StudentRecruitService {
    
    /**
     * 保存或更新学生招聘信息
     * @param studentRecruit 学生招聘信息
     * @return 保存后的学生招聘信息
     */
    StudentRecruit saveOrUpdate(StudentRecruit studentRecruit);
    
    /**
     * 根据ID获取学生招聘信息
     * @param id 学生招聘信息ID
     * @return 学生招聘信息
     */
    StudentRecruit getById(Long id);
    
    /**
     * 根据ID删除学生招聘信息
     * @param id 学生招聘信息ID
     */
    void deleteById(Long id);
    
    /**
     * 根据微信用户ID获取学生招聘信息列表
     * @param wechatUserId 微信用户ID
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> getByWechatUserId(Long wechatUserId);
    
    /**
     * 获取所有发布中的学生招聘信息
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> getAllPublished();
    
    /**
     * 根据擅长科目获取发布中的学生招聘信息
     * @param goodSubjects 擅长科目
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> getByGoodSubjects(String goodSubjects);
    
    /**
     * 更新学生招聘信息状态
     * @param id 学生招聘信息ID
     * @param status 新状态：0-草稿，1-发布中，2-已结束
     * @return 更新后的学生招聘信息
     */
    StudentRecruit updateStatus(Long id, Integer status);
    
    /**
     * 根据微信用户ID获取草稿列表
     * @param wechatUserId 微信用户ID
     * @return 草稿列表
     */
    List<StudentRecruit> getDraftsByWechatUserId(Long wechatUserId);
}