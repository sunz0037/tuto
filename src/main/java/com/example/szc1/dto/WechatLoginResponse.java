package com.example.szc1.dto;

/**
 * 微信登录响应
 */
public class WechatLoginResponse {
    private String openid;
    private String unionid;
    private String sessionKey;

    public WechatLoginResponse() {
    }

    public WechatLoginResponse(String openid, String unionid, String sessionKey) {
        this.openid = openid;
        this.unionid = unionid;
        this.sessionKey = sessionKey;
    }

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public String getUnionid() {
        return unionid;
    }

    public void setUnionid(String unionid) {
        this.unionid = unionid;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }
}
