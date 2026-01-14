package com.example.szc1.repository;

import com.example.szc1.entity.ContactRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 联系请求数据访问接口
 */
@Repository
public interface ContactRequestRepository extends JpaRepository<ContactRequest, Long> {
    
    /**
     * 根据招聘信息ID和类型查找联系请求
     */
    List<ContactRequest> findByRecruitIdAndRecruitType(Long recruitId, String recruitType);
    
    /**
     * 根据请求者openid查找联系请求
     */
    List<ContactRequest> findByRequesterOpenid(String requesterOpenid);
    
    /**
     * 根据目标openid查找联系请求
     */
    List<ContactRequest> findByTargetOpenid(String targetOpenid);
    
    /**
     * 根据请求者和招聘信息查找联系请求
     */
    ContactRequest findByRequesterOpenidAndRecruitIdAndRecruitType(String requesterOpenid, Long recruitId, String recruitType);
}

