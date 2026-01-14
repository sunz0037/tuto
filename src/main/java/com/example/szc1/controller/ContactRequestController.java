package com.example.szc1.controller;

import com.example.szc1.entity.ContactRequest;
import com.example.szc1.service.ContactRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 联系请求控制器
 */
@RestController
@RequestMapping("/api/contact-requests")
public class ContactRequestController {
    
    private final ContactRequestService contactRequestService;
    
    @Autowired
    public ContactRequestController(ContactRequestService contactRequestService) {
        this.contactRequestService = contactRequestService;
    }
    
    /**
     * 创建联系请求
     * @param contactRequest 联系请求信息
     * @return 创建后的联系请求
     */
    @PostMapping(produces = "application/json; charset=UTF-8", consumes = "application/json; charset=UTF-8")
    public ResponseEntity<ContactRequest> createContactRequest(@RequestBody ContactRequest contactRequest) {
        try {
            System.out.println("收到联系请求：招聘ID=" + contactRequest.getRecruitId() + 
                             ", 类型=" + contactRequest.getRecruitType() + 
                             ", 请求者=" + contactRequest.getRequesterOpenid() +
                             ", 目标=" + contactRequest.getTargetOpenid());
            
            ContactRequest created = contactRequestService.createContactRequest(contactRequest);
            System.out.println("联系请求创建成功，ID=" + created.getId());
            
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println("创建联系请求失败：" + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * 根据ID获取联系请求
     * @param id 联系请求ID
     * @return 联系请求
     */
    @GetMapping("/{id}")
    public ResponseEntity<ContactRequest> getContactRequestById(@PathVariable Long id) {
        ContactRequest contactRequest = contactRequestService.getById(id);
        if (contactRequest != null) {
            return new ResponseEntity<>(contactRequest, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * 根据请求者openid获取联系请求列表
     * @param requesterOpenid 请求者openid
     * @return 联系请求列表
     */
    @GetMapping("/requester/{requesterOpenid}")
    public ResponseEntity<java.util.List<ContactRequest>> getContactRequestsByRequester(@PathVariable String requesterOpenid) {
        java.util.List<ContactRequest> requests = contactRequestService.getByRequesterOpenid(requesterOpenid);
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }
    
    /**
     * 根据目标openid获取联系请求列表
     * @param targetOpenid 目标openid
     * @return 联系请求列表
     */
    @GetMapping("/target/{targetOpenid}")
    public ResponseEntity<java.util.List<ContactRequest>> getContactRequestsByTarget(@PathVariable String targetOpenid) {
        java.util.List<ContactRequest> requests = contactRequestService.getByTargetOpenid(targetOpenid);
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }
}

