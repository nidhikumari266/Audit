package com.customer.Customer.service;

import com.customer.Customer.entity.Audit;
import com.customer.Customer.repository.AuditRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    @Autowired
    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }


    public Audit create(Audit audit) {
      return  auditRepository.save(audit);
    }
}
