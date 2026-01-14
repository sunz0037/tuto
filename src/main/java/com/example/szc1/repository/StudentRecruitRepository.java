package com.example.szc1.repository;

import com.example.szc1.entity.StudentRecruit;
import com.example.szc1.entity.WechatUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 学生招聘信息数据访问接口
 */
@Repository
public interface StudentRecruitRepository extends JpaRepository<StudentRecruit, Long> {
    
    /**
     * 根据微信用户查找学生招聘信息
     * @param wechatUser 微信用户
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByWechatUser(WechatUser wechatUser);
    
    /**
     * 根据微信用户ID查找学生招聘信息
     * @param wechatUserId 微信用户ID
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByWechatUserId(Long wechatUserId);
    
    /**
     * 根据状态查找学生招聘信息
     * @param status 状态：0-草稿，1-发布中，2-已结束
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByStatus(Integer status);
    
    /**
     * 根据状态查找学生招聘信息，按发布时间倒序排序
     * @param status 状态：0-草稿，1-发布中，2-已结束
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByStatusOrderByCreatedAtDesc(Integer status);
    
    /**
     * 根据学科和状态查找学生招聘信息
     * @param goodSubjects 擅长科目
     * @param status 状态
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByGoodSubjectsAndStatus(String goodSubjects, Integer status);
    
    /**
     * 查找所有未删除的学生招聘信息
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByDeletedFalse();
    
    /**
     * 根据状态查找未删除的学生招聘信息
     * @param status 状态
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByStatusAndDeletedFalse(Integer status);
    
    /**
     * 根据状态查找未删除的学生招聘信息，按发布时间倒序排序
     * @param status 状态
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByStatusAndDeletedFalseOrderByCreatedAtDesc(Integer status);
    
    /**
     * 根据微信用户ID查找未删除的学生招聘信息
     * @param wechatUserId 微信用户ID
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByWechatUserIdAndDeletedFalse(Long wechatUserId);
    
    /**
     * 根据微信用户ID和状态查找未删除的学生招聘信息，按发布时间倒序排序
     * @param wechatUserId 微信用户ID
     * @param status 状态：0-草稿，1-发布中，2-已结束
     * @return 学生招聘信息列表
     */
    List<StudentRecruit> findByWechatUserIdAndStatusAndDeletedFalseOrderByCreatedAtDesc(Long wechatUserId, Integer status);
    
    /**
     * 根据状态查找未删除的学生招聘信息，立即加载关联的微信用户对象
     * @param status 状态：1-发布中
     * @return 学生招聘信息列表
     */
    @Query("SELECT sr FROM StudentRecruit sr JOIN FETCH sr.wechatUser WHERE sr.status = :status AND sr.deleted = false ORDER BY sr.createdAt DESC")
    List<StudentRecruit> findByStatusAndDeletedFalseWithWechatUser(Integer status);
}