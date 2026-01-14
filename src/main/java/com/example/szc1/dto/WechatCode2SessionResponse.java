package com.example.szc1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 微信 code2Session API 响应
 */
public class WechatCode2SessionResponse {
    @JsonProperty("openid")
    private String openid;
    
    @JsonProperty("session_key")
    private String sessionKey;
    
    @JsonProperty("unionid")
    private String unionid;
    
    @JsonProperty("errcode")
    private Integer errcode;
    
    @JsonProperty("errmsg")
    private String errmsg;

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }

    public String getUnionid() {
        return unionid;
    }

    public void setUnionid(String unionid) {
        this.unionid = unionid;
    }

    public Integer getErrcode() {
        return errcode;
    }

    public void setErrcode(Integer errcode) {
        this.errcode = errcode;
    }

    public String getErrmsg() {
        return errmsg;
    }

    public void setErrmsg(String errmsg) {
        this.errmsg = errmsg;
    }
    
    public boolean isSuccess() {
        return errcode == null || errcode == 0;
    }
}
