package com.example.szc1.service.impl;

import com.example.szc1.entity.Favorite;
import com.example.szc1.repository.FavoriteRepository;
import com.example.szc1.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收藏服务实现类
 */
@Service
public class FavoriteServiceImpl implements FavoriteService {
    
    private final FavoriteRepository favoriteRepository;
    
    @Autowired
    public FavoriteServiceImpl(FavoriteRepository favoriteRepository) {
        this.favoriteRepository = favoriteRepository;
    }
    
    @Override
    public Favorite addFavorite(Long wechatUserId, Long recruitId, String recruitType) {
        // 检查是否已收藏
        Favorite existing = favoriteRepository.findByWechatUserIdAndRecruitIdAndRecruitType(
            wechatUserId, recruitId, recruitType).orElse(null);
        
        if (existing != null) {
            // 如果已收藏，直接返回
            return existing;
        }
        
        // 创建新收藏
        Favorite favorite = new Favorite();
        favorite.setWechatUserId(wechatUserId);
        favorite.setRecruitId(recruitId);
        favorite.setRecruitType(recruitType);
        
        return favoriteRepository.save(favorite);
    }
    
    @Override
    public void removeFavorite(Long wechatUserId, Long recruitId, String recruitType) {
        favoriteRepository.deleteByWechatUserIdAndRecruitIdAndRecruitType(wechatUserId, recruitId, recruitType);
    }
    
    @Override
    public List<Favorite> getUserFavorites(Long wechatUserId) {
        return favoriteRepository.findByWechatUserIdOrderByCreatedAtDesc(wechatUserId);
    }
    
    @Override
    public boolean isFavorited(Long wechatUserId, Long recruitId, String recruitType) {
        return favoriteRepository.existsByWechatUserIdAndRecruitIdAndRecruitType(wechatUserId, recruitId, recruitType);
    }
}
