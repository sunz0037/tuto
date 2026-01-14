package com.example.szc1.service;

import com.example.szc1.entity.ContactRequest;

import java.util.List;

/**
 * 联系请求服务接口
 */
public interface ContactRequestService {
    
    /**
     * 创建联系请求
     */
    ContactRequest createContactRequest(ContactRequest contactRequest);
    
    /**
     * 根据ID获取联系请求
     */
    ContactRequest getById(Long id);
    
    /**
     * 根据招聘信息ID和类型获取联系请求列表
     */
    List<ContactRequest> getByRecruitIdAndType(Long recruitId, String recruitType);
    
    /**
     * 根据请求者openid获取联系请求列表
     */
    List<ContactRequest> getByRequesterOpenid(String requesterOpenid);
    
    /**
     * 根据目标openid获取联系请求列表
     */
    List<ContactRequest> getByTargetOpenid(String targetOpenid);
}

