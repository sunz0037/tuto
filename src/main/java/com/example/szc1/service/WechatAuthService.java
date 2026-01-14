package com.example.szc1.service;

import com.example.szc1.dto.WechatCode2SessionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.HashMap;
import java.util.Map;

/**
 * 微信认证服务
 */
@Service
public class WechatAuthService {
    
    @Value("${wechat.appid}")
    private String appId;
    
    @Value("${wechat.secret}")
    private String appSecret;
    
    @Value("${wechat.api.code2session}")
    private String code2SessionUrl;
    
    private final RestTemplate restTemplate;
    
    public WechatAuthService() {
        this.restTemplate = new RestTemplate();
    }
    
    /**
     * 通过 code 获取 openid 和 session_key
     * @param code 微信登录code
     * @return 微信登录信息
     * @throws Exception 如果调用微信API失败
     */
    public WechatCode2SessionResponse code2Session(String code) throws Exception {
        // 构建请求URL
        String url = UriComponentsBuilder.fromHttpUrl(code2SessionUrl)
                .queryParam("appid", appId)
                .queryParam("secret", appSecret)
                .queryParam("js_code", code)
                .queryParam("grant_type", "authorization_code")
                .toUriString();
        
        System.out.println("========== 调用微信 code2Session API ==========");
        System.out.println("URL: " + url.replace(appSecret, "***"));
        System.out.println("Code: " + code);
        
        try {
            // 调用微信API
            WechatCode2SessionResponse response = restTemplate.getForObject(url, WechatCode2SessionResponse.class);
            
            if (response == null) {
                throw new Exception("微信API返回为空");
            }
            
            if (!response.isSuccess()) {
                String errorMsg = String.format("微信API返回错误: errcode=%d, errmsg=%s", 
                    response.getErrcode(), response.getErrmsg());
                System.err.println(errorMsg);
                throw new Exception(errorMsg);
            }
            
            System.out.println("========== 微信 code2Session 成功 ==========");
            System.out.println("OpenID: " + response.getOpenid());
            System.out.println("UnionID: " + (response.getUnionid() != null ? response.getUnionid() : "无"));
            
            return response;
        } catch (Exception e) {
            System.err.println("========== 调用微信 code2Session 失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
    /**
     * 获取微信 access_token（用于调用其他微信API）
     * @return access_token
     * @throws Exception 如果调用微信API失败
     */
    public String getAccessToken() throws Exception {
        String url = UriComponentsBuilder.fromHttpUrl("https://api.weixin.qq.com/cgi-bin/token")
                .queryParam("grant_type", "client_credential")
                .queryParam("appid", appId)
                .queryParam("secret", appSecret)
                .toUriString();
        
        System.out.println("========== 获取微信 access_token ==========");
        System.out.println("URL: " + url.replace(appSecret, "***"));
        
        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            
            if (response == null) {
                throw new Exception("微信API返回为空");
            }
            
            if (response.containsKey("errcode")) {
                String errorMsg = String.format("微信API返回错误: errcode=%s, errmsg=%s", 
                    response.get("errcode"), response.get("errmsg"));
                System.err.println(errorMsg);
                throw new Exception(errorMsg);
            }
            
            String accessToken = (String) response.get("access_token");
            if (accessToken == null || accessToken.isEmpty()) {
                throw new Exception("access_token为空");
            }
            
            System.out.println("========== 获取 access_token 成功 ==========");
            System.out.println("Access Token: " + accessToken.substring(0, Math.min(20, accessToken.length())) + "...");
            
            return accessToken;
        } catch (Exception e) {
            System.err.println("========== 获取 access_token 失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
    /**
     * 通过 code 获取用户手机号（新方式，2023年8月后）
     * @param code 获取手机号的code
     * @return 手机号
     * @throws Exception 如果调用微信API失败
     */
    public String getPhoneNumber(String code) throws Exception {
        // 先获取 access_token
        String accessToken = getAccessToken();
        
        // 构建请求URL
        String url = UriComponentsBuilder.fromHttpUrl("https://api.weixin.qq.com/wxa/business/getuserphonenumber")
                .queryParam("access_token", accessToken)
                .toUriString();
        
        System.out.println("========== 获取用户手机号 ==========");
        System.out.println("URL: " + url.replace(accessToken, "***"));
        System.out.println("Code: " + code);
        
        try {
            // 构建请求体
            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("code", code);
            
            // 设置请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, String>> request = new HttpEntity<>(requestBody, headers);
            
            // 调用微信API
            Map<String, Object> response = restTemplate.exchange(url, HttpMethod.POST, request, Map.class).getBody();
            
            if (response == null) {
                throw new Exception("微信API返回为空");
            }
            
            if (response.containsKey("errcode")) {
                Integer errcode = (Integer) response.get("errcode");
                if (errcode != null && errcode != 0) {
                    String errorMsg = String.format("微信API返回错误: errcode=%d, errmsg=%s", 
                        errcode, response.get("errmsg"));
                    System.err.println(errorMsg);
                    throw new Exception(errorMsg);
                }
            }
            
            // 获取手机号信息
            Map<String, Object> phoneInfo = (Map<String, Object>) response.get("phone_info");
            if (phoneInfo == null) {
                throw new Exception("phone_info为空");
            }
            
            String phoneNumber = (String) phoneInfo.get("phoneNumber");
            if (phoneNumber == null || phoneNumber.isEmpty()) {
                throw new Exception("phoneNumber为空");
            }
            
            System.out.println("========== 获取手机号成功 ==========");
            System.out.println("手机号: " + phoneNumber);
            
            return phoneNumber;
        } catch (Exception e) {
            System.err.println("========== 获取手机号失败 ==========");
            System.err.println("错误信息: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
