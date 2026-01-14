package com.example.szc1.service.impl;

import com.example.szc1.entity.ContactRequest;
import com.example.szc1.repository.ContactRequestRepository;
import com.example.szc1.service.ContactRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 联系请求服务实现类
 */
@Service
public class ContactRequestServiceImpl implements ContactRequestService {
    
    private final ContactRequestRepository contactRequestRepository;
    
    @Autowired
    public ContactRequestServiceImpl(ContactRequestRepository contactRequestRepository) {
        this.contactRequestRepository = contactRequestRepository;
    }
    
    @Override
    public ContactRequest createContactRequest(ContactRequest contactRequest) {
        // 检查是否已经存在相同的请求
        ContactRequest existing = contactRequestRepository.findByRequesterOpenidAndRecruitIdAndRecruitType(
            contactRequest.getRequesterOpenid(),
            contactRequest.getRecruitId(),
            contactRequest.getRecruitType()
        );
        
        if (existing != null) {
            // 如果已存在，返回现有请求
            return existing;
        }
        
        // 创建新请求
        return contactRequestRepository.save(contactRequest);
    }
    
    @Override
    public ContactRequest getById(Long id) {
        return contactRequestRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<ContactRequest> getByRecruitIdAndType(Long recruitId, String recruitType) {
        return contactRequestRepository.findByRecruitIdAndRecruitType(recruitId, recruitType);
    }
    
    @Override
    public List<ContactRequest> getByRequesterOpenid(String requesterOpenid) {
        return contactRequestRepository.findByRequesterOpenid(requesterOpenid);
    }
    
    @Override
    public List<ContactRequest> getByTargetOpenid(String targetOpenid) {
        return contactRequestRepository.findByTargetOpenid(targetOpenid);
    }
}

