package com.example.szc1.controller;

import com.example.szc1.entity.Favorite;
import com.example.szc1.entity.WechatUser;
import com.example.szc1.service.FavoriteService;
import com.example.szc1.service.WechatUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 收藏控制器
 */
@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {
    
    private final FavoriteService favoriteService;
    private final WechatUserService wechatUserService;
    
    @Autowired
    public FavoriteController(FavoriteService favoriteService, WechatUserService wechatUserService) {
        this.favoriteService = favoriteService;
        this.wechatUserService = wechatUserService;
    }
    
    /**
     * 添加收藏
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型：teacher/student
     * @param openid 微信用户openid（从请求头获取）
     * @return 收藏信息
     */
    @PostMapping("/{recruitId}/{recruitType}")
    public ResponseEntity<?> addFavorite(
            @PathVariable Long recruitId,
            @PathVariable String recruitType,
            @RequestHeader(value = "openid", required = false) String openid) {
        
        if (openid == null || openid.isEmpty()) {
            return new ResponseEntity<>("openid不能为空", HttpStatus.BAD_REQUEST);
        }
        
        // 根据openid查找微信用户
        WechatUser wechatUser = wechatUserService.getByOpenid(openid);
        if (wechatUser == null) {
            return new ResponseEntity<>("用户不存在", HttpStatus.NOT_FOUND);
        }
        
        try {
            Favorite favorite = favoriteService.addFavorite(wechatUser.getId(), recruitId, recruitType);
            return new ResponseEntity<>(favorite, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("添加收藏失败: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>("添加收藏失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 取消收藏
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型：teacher/student
     * @param openid 微信用户openid（从请求头获取）
     * @return 操作结果
     */
    @DeleteMapping("/{recruitId}/{recruitType}")
    public ResponseEntity<?> removeFavorite(
            @PathVariable Long recruitId,
            @PathVariable String recruitType,
            @RequestHeader(value = "openid", required = false) String openid) {
        
        if (openid == null || openid.isEmpty()) {
            return new ResponseEntity<>("openid不能为空", HttpStatus.BAD_REQUEST);
        }
        
        // 根据openid查找微信用户
        WechatUser wechatUser = wechatUserService.getByOpenid(openid);
        if (wechatUser == null) {
            return new ResponseEntity<>("用户不存在", HttpStatus.NOT_FOUND);
        }
        
        try {
            favoriteService.removeFavorite(wechatUser.getId(), recruitId, recruitType);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            System.err.println("取消收藏失败: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>("取消收藏失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 获取当前用户的所有收藏
     * @param openid 微信用户openid（从请求头获取）
     * @return 收藏列表（未授权时返回空列表，不返回错误）
     */
    @GetMapping
    public ResponseEntity<?> getUserFavorites(
            @RequestHeader(value = "openid", required = false) String openid) {
        
        // 未授权时返回空列表，不返回错误，避免影响用户体验
        if (openid == null || openid.isEmpty()) {
            System.out.println("========== 获取收藏列表：openid为空，返回空列表 ==========");
            return new ResponseEntity<>(new java.util.ArrayList<>(), HttpStatus.OK);
        }
        
        // 根据openid查找微信用户
        WechatUser wechatUser = wechatUserService.getByOpenid(openid);
        if (wechatUser == null) {
            System.out.println("========== 获取收藏列表：用户不存在（openid: " + openid + "），返回空列表 ==========");
            // 用户不存在时也返回空列表，而不是404错误，避免影响用户体验
            return new ResponseEntity<>(new java.util.ArrayList<>(), HttpStatus.OK);
        }
        
        try {
            List<Favorite> favorites = favoriteService.getUserFavorites(wechatUser.getId());
            System.out.println("========== 获取收藏列表成功，用户ID: " + wechatUser.getId() + "，收藏数量: " + (favorites != null ? favorites.size() : 0) + " ==========");
            return new ResponseEntity<>(favorites != null ? favorites : new java.util.ArrayList<>(), HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 获取收藏列表失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            // 异常时也返回空列表，而不是500错误，避免影响用户体验
            return new ResponseEntity<>(new java.util.ArrayList<>(), HttpStatus.OK);
        }
    }
    
    /**
     * 检查是否已收藏
     * @param recruitId 招聘信息ID
     * @param recruitType 招聘类型：teacher/student
     * @param openid 微信用户openid（从请求头获取）
     * @return 是否已收藏
     */
    @GetMapping("/check/{recruitId}/{recruitType}")
    public ResponseEntity<?> checkFavorite(
            @PathVariable Long recruitId,
            @PathVariable String recruitType,
            @RequestHeader(value = "openid", required = false) String openid) {
        
        if (openid == null || openid.isEmpty()) {
            return new ResponseEntity<>("openid不能为空", HttpStatus.BAD_REQUEST);
        }
        
        // 根据openid查找微信用户
        WechatUser wechatUser = wechatUserService.getByOpenid(openid);
        if (wechatUser == null) {
            return new ResponseEntity<>("用户不存在", HttpStatus.NOT_FOUND);
        }
        
        try {
            boolean isFavorited = favoriteService.isFavorited(wechatUser.getId(), recruitId, recruitType);
            Map<String, Object> result = new HashMap<>();
            result.put("isFavorited", isFavorited);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("检查收藏状态失败: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>("检查收藏状态失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 批量检查收藏状态
     * @param recruitIds 招聘信息ID列表（逗号分隔）
     * @param recruitType 招聘类型：teacher/student
     * @param openid 微信用户openid（从请求头获取）
     * @return 收藏状态映射
     */
    @GetMapping("/batch-check/{recruitType}")
    public ResponseEntity<?> batchCheckFavorites(
            @RequestParam String recruitIds,
            @PathVariable String recruitType,
            @RequestHeader(value = "openid", required = false) String openid) {
        
        if (openid == null || openid.isEmpty()) {
            return new ResponseEntity<>("openid不能为空", HttpStatus.BAD_REQUEST);
        }
        
        // 根据openid查找微信用户
        WechatUser wechatUser = wechatUserService.getByOpenid(openid);
        if (wechatUser == null) {
            return new ResponseEntity<>("用户不存在", HttpStatus.NOT_FOUND);
        }
        
        try {
            Map<String, Boolean> result = new HashMap<>();
            String[] ids = recruitIds.split(",");
            for (String idStr : ids) {
                try {
                    Long recruitId = Long.parseLong(idStr.trim());
                    boolean isFavorited = favoriteService.isFavorited(wechatUser.getId(), recruitId, recruitType);
                    result.put(recruitId.toString(), isFavorited);
                } catch (NumberFormatException e) {
                    // 忽略无效的ID
                }
            }
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("批量检查收藏状态失败: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>("批量检查收藏状态失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
