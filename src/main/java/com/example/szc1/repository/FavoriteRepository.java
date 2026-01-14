package com.example.szc1.repository;

import com.example.szc1.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 收藏数据访问接口
 */
@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    
    /**
     * 根据微信用户ID查找所有收藏
     * @param wechatUserId 微信用户ID
     * @return 收藏列表
     */
    List<Favorite> findByWechatUserIdOrderByCreatedAtDesc(Long wechatUserId);
    
    /**
     * 根据微信用户ID、招聘信息ID和类型查找收藏
     * @param wechatUserId 微信用户ID
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型
     * @return 收藏信息
     */
    Optional<Favorite> findByWechatUserIdAndRecruitIdAndRecruitType(Long wechatUserId, Long recruitId, String recruitType);
    
    /**
     * 根据微信用户ID、招聘信息ID和类型删除收藏
     * @param wechatUserId 微信用户ID
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型
     */
    void deleteByWechatUserIdAndRecruitIdAndRecruitType(Long wechatUserId, Long recruitId, String recruitType);
    
    /**
     * 检查是否存在收藏
     * @param wechatUserId 微信用户ID
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型
     * @return 是否存在
     */
    boolean existsByWechatUserIdAndRecruitIdAndRecruitType(Long wechatUserId, Long recruitId, String recruitType);
}
