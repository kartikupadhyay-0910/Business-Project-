package com.example.Business.service.impl;

import com.example.Business.dto.BusinessRequest;
import com.example.Business.entity.Business;
import com.example.Business.exception.BadRequestException;
import com.example.Business.exception.ResourceNotFoundException;
import com.example.Business.repository.BusinessRepository;
import com.example.Business.service.BusinessService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
@Transactional
public class BusinessServiceImpl implements BusinessService {
    private final BusinessRepository repository;

    public BusinessServiceImpl(BusinessRepository repository) {
        this.repository = repository;
    }

    @Override
    public Business saveBusiness(BusinessRequest req) {
        if (repository.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already in use");
        }
        if (repository.existsByMobile(req.getMobile())) {
            throw new BadRequestException("Mobile already in use");
        }

        Business entity = Business.builder()
                .businessName(req.getBusinessName())
                .ownerName(req.getOwnerName())
                .email(req.getEmail())
                .mobile(req.getMobile())
                .chatbotUrl(req.getChatbotUrl())
                .apiKey(req.getApiKey())
                .isActive(true)
                .build();

        return repository.save(entity);
    }

    @Override
    public Business updateBusiness(Long id, BusinessRequest req) throws BadRequestException {
        Optional<Business> opt = repository.findById(id);
        if (opt.isEmpty()) throw new ResourceNotFoundException("Business not found with id: " + id);

        Business existing = opt.get();

        if (!existing.getEmail().equals(req.getEmail()) && repository.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already in use by another business");
        }
        if (!existing.getMobile().equals(req.getMobile()) && repository.existsByMobile(req.getMobile())) {
            throw new BadRequestException("Mobile already in use by another business");
        }

        existing.setBusinessName(req.getBusinessName());
        existing.setOwnerName(req.getOwnerName());
        existing.setEmail(req.getEmail());
        existing.setMobile(req.getMobile());
        existing.setChatbotUrl(req.getChatbotUrl());
        existing.setApiKey(req.getApiKey());

        return repository.save(existing);
    }

    @Override
    public void deleteBusinessById(Long id) {
        Business b = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Business not found with id: " + id));
        b.setIsActive(false);
        repository.save(b);
    }

    @Override
    public Page<Business> getAllBusinesses(Pageable pageable) {
        return repository.findAll(pageable);
    }

}
