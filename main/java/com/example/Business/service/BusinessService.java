package com.example.Business.service;

import com.example.Business.dto.BusinessRequest;
import com.example.Business.entity.Business;
import com.example.Business.exception.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BusinessService {
    Business saveBusiness(BusinessRequest request);
    Business updateBusiness(Long id, BusinessRequest request) throws BadRequestException;
    void deleteBusinessById(Long id);
    Page<Business> getAllBusinesses(Pageable pageable);
}
