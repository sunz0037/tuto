package com.example.szc1.service;

import com.example.szc1.entity.Favorite;

import java.util.List;

/**
 * 收藏服务接口
 */
public interface FavoriteService {
    
    /**
     * 添加收藏
     * @param wechatUserId 微信用户ID
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型：teacher/student
     * @return 收藏信息
     */
    Favorite addFavorite(Long wechatUserId, Long recruitId, String recruitType);
    
    /**
     * 取消收藏
     * @param wechatUserId 微信用户ID
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型：teacher/student
     */
    void removeFavorite(Long wechatUserId, Long recruitId, String recruitType);
    
    /**
     * 获取用户的所有收藏
     * @param wechatUserId 微信用户ID
     * @return 收藏列表
     */
    List<Favorite> getUserFavorites(Long wechatUserId);
    
    /**
     * 检查是否已收藏
     * @param wechatUserId 微信用户ID
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型：teacher/student
     * @return 是否已收藏
     */
    boolean isFavorited(Long wechatUserId, Long recruitId, String recruitType);
}
