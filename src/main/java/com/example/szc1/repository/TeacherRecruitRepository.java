package com.example.szc1.repository;

import com.example.szc1.entity.TeacherRecruit;
import com.example.szc1.entity.WechatUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 教师招聘信息数据访问接口
 */
@Repository
public interface TeacherRecruitRepository extends JpaRepository<TeacherRecruit, Long> {
    
    /**
     * 根据微信用户查找教师招聘信息
     * @param wechatUser 微信用户
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByWechatUser(WechatUser wechatUser);
    
    /**
     * 根据微信用户ID查找教师招聘信息
     * @param wechatUserId 微信用户ID
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByWechatUserId(Long wechatUserId);
    
    /**
     * 根据状态查找教师招聘信息
     * @param status 状态：0-草稿，1-发布中，2-已结束
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByStatus(Integer status);
    
    /**
     * 根据状态查找教师招聘信息，按发布时间倒序排序
     * @param status 状态：0-草稿，1-发布中，2-已结束
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByStatusOrderByCreatedAtDesc(Integer status);
    
    /**
     * 根据学科和状态查找教师招聘信息
     * @param subject 学科
     * @param status 状态
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findBySubjectAndStatus(String subject, Integer status);
    
    /**
     * 查找所有未删除的教师招聘信息
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByDeletedFalse();
    
    /**
     * 根据状态查找未删除的教师招聘信息
     * @param status 状态
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByStatusAndDeletedFalse(Integer status);
    
    /**
     * 根据状态查找未删除的教师招聘信息，按发布时间倒序排序
     * @param status 状态
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByStatusAndDeletedFalseOrderByCreatedAtDesc(Integer status);
    
    /**
     * 根据微信用户ID查找未删除的教师招聘信息
     * @param wechatUserId 微信用户ID
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByWechatUserIdAndDeletedFalse(Long wechatUserId);
    
    /**
     * 根据微信用户ID和状态查找未删除的教师招聘信息，按发布时间倒序排序
     * @param wechatUserId 微信用户ID
     * @param status 状态：0-草稿，1-发布中，2-已结束
     * @return 教师招聘信息列表
     */
    List<TeacherRecruit> findByWechatUserIdAndStatusAndDeletedFalseOrderByCreatedAtDesc(Long wechatUserId, Integer status);
    
    /**
     * 根据状态查找未删除的教师招聘信息，立即加载关联的微信用户对象
     * @param status 状态：1-发布中
     * @return 教师招聘信息列表
     */
    @Query("SELECT tr FROM TeacherRecruit tr JOIN FETCH tr.wechatUser WHERE tr.status = :status AND tr.deleted = false ORDER BY tr.createdAt DESC")
    List<TeacherRecruit> findByStatusAndDeletedFalseWithWechatUser(Integer status);
}