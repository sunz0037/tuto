package com.example.szc1.controller;

import com.example.szc1.dto.WechatCode2SessionResponse;
import com.example.szc1.dto.WechatLoginRequest;
import com.example.szc1.dto.WechatLoginResponse;
import com.example.szc1.entity.LoginLog;
import com.example.szc1.entity.WechatUser;
import com.example.szc1.service.LoginLogService;
import com.example.szc1.service.WechatAuthService;
import com.example.szc1.service.WechatUserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;


/**
 * 微信用户控制器
 */
@RestController
@RequestMapping("/api/wechat")
public class WechatUserController {
    
    private final WechatUserService wechatUserService;
    private final LoginLogService loginLogService;
    private final WechatAuthService wechatAuthService;
    
    @Autowired
    public WechatUserController(WechatUserService wechatUserService, LoginLogService loginLogService, WechatAuthService wechatAuthService) {
        this.wechatUserService = wechatUserService;
        this.loginLogService = loginLogService;
        this.wechatAuthService = wechatAuthService;
    }
    
    /**
     * 微信登录（code 换取 openid）
     * @param request 包含 code 的登录请求
     * @return 登录响应，包含 openid、unionid、sessionKey
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody WechatLoginRequest request) {
        try {
            if (request.getCode() == null || request.getCode().isEmpty()) {
                return new ResponseEntity<>("code不能为空", HttpStatus.BAD_REQUEST);
            }
            
            // 调用微信API获取openid和sessionKey
            WechatCode2SessionResponse code2SessionResponse = wechatAuthService.code2Session(request.getCode());
            
            // 构建响应
            WechatLoginResponse loginResponse = new WechatLoginResponse(
                code2SessionResponse.getOpenid(),
                code2SessionResponse.getUnionid(),
                code2SessionResponse.getSessionKey()
            );
            
            return new ResponseEntity<>(loginResponse, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("微信登录失败: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>("登录失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 保存或更新微信用户信息
     * @param request 微信用户请求信息
     * @param httpRequest HTTP请求对象，用于获取IP地址和UserAgent
     * @return 保存后的微信用户信息
     */
    @PostMapping("/user")
    public ResponseEntity<?> saveOrUpdateWechatUser(@RequestBody WechatUser request, HttpServletRequest httpRequest) {
        try {
            // 验证openid不能为空
            if (request.getOpenid() == null || request.getOpenid().trim().isEmpty()) {
                return new ResponseEntity<>("openid不能为空", HttpStatus.BAD_REQUEST);
            }
            
            // 检查用户是否已存在
            WechatUser existingUser = wechatUserService.getByOpenid(request.getOpenid());
            WechatUser wechatUser;
            boolean isNewUser = false;
            
            if (existingUser != null) {
                // 更新现有用户信息
                existingUser.setNickname(request.getNickname());
                existingUser.setGender(request.getGender());
                existingUser.setLanguage(request.getLanguage());
                existingUser.setCity(request.getCity());
                existingUser.setProvince(request.getProvince());
                existingUser.setCountry(request.getCountry());
                existingUser.setAvatarUrl(request.getAvatarUrl());
                if (request.getUnionid() != null) {
                    existingUser.setUnionid(request.getUnionid());
                }
                wechatUser = wechatUserService.saveOrUpdate(existingUser);
            } else {
                // 创建新用户
                isNewUser = true;
                wechatUser = wechatUserService.saveOrUpdate(request);
            }
            
            // 记录登录日志（每次保存/更新用户信息都视为一次登录）
            try {
                String ipAddress = getClientIpAddress(httpRequest);
                String userAgent = httpRequest.getHeader("User-Agent");
                System.out.println("========== 开始记录登录日志 ==========");
                System.out.println("用户ID: " + wechatUser.getId());
                System.out.println("OpenID: " + wechatUser.getOpenid());
                System.out.println("IP地址: " + ipAddress);
                System.out.println("User-Agent: " + userAgent);
                System.out.println("是否新用户: " + isNewUser);
                
                LoginLog loginLog = loginLogService.logLogin(wechatUser, ipAddress, userAgent);
                
                System.out.println("========== 登录日志记录成功 ==========");
                System.out.println("登录日志ID: " + loginLog.getId());
                System.out.println("登录时间: " + loginLog.getLoginTime());
                System.out.println("登录状态: " + loginLog.getStatus());
            } catch (Exception e) {
                // 记录登录日志失败不影响主流程，但需要详细记录错误
                System.err.println("========== 记录登录日志失败 ==========");
                System.err.println("错误信息: " + e.getMessage());
                System.err.println("错误堆栈: ");
                e.printStackTrace();
            }
            
            return new ResponseEntity<>(wechatUser, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 保存或更新微信用户信息失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            System.err.println("错误堆栈: ");
            e.printStackTrace();
            return new ResponseEntity<>("保存用户信息失败: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 获取客户端IP地址
     * @param request HTTP请求对象
     * @return IP地址
     */
    private String getClientIpAddress(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        // 如果是多个IP，取第一个
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }
    
    /**
     * 获取用户手机号（通过code）
     * @param requestBody 包含 code 和 openid 的请求体
     * @return 手机号
     */
    @PostMapping("/phone")
    public ResponseEntity<?> getPhoneNumber(@RequestBody Map<String, String> requestBody) {
        try {
            String code = requestBody.get("code");
            String openid = requestBody.get("openid");
            
            // 验证参数
            if (code == null || code.isEmpty()) {
                return new ResponseEntity<>("code不能为空", HttpStatus.BAD_REQUEST);
            }
            
            if (openid == null || openid.isEmpty()) {
                return new ResponseEntity<>("openid不能为空", HttpStatus.BAD_REQUEST);
            }
            
            // 验证 openid 是否存在
            WechatUser wechatUser = wechatUserService.getByOpenid(openid);
            if (wechatUser == null) {
                return new ResponseEntity<>("用户不存在", HttpStatus.NOT_FOUND);
            }
            
            System.out.println("========== 开始获取用户手机号 ==========");
            System.out.println("OpenID: " + openid);
            System.out.println("Code: " + code);
            
            // 调用微信API获取手机号
            String phoneNumber = wechatAuthService.getPhoneNumber(code);
            
            System.out.println("========== 获取手机号成功 ==========");
            System.out.println("手机号: " + phoneNumber);
            
            // 返回手机号
            Map<String, String> response = new HashMap<>();
            response.put("phoneNumber", phoneNumber);
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("========== 获取手机号失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "获取手机号失败: " + e.getMessage());
            
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}