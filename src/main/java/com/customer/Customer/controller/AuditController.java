package com.customer.Customer.controller;

import com.customer.Customer.entity.Audit;
import com.customer.Customer.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/audit")
public class AuditController {

    @Autowired
    private AuditService auditService;

    @PostMapping("/save")
    public ResponseEntity<Audit> saveAudit(@RequestBody Audit audit){
        Audit auditSaved = auditService.create(audit);
        return ResponseEntity.status(HttpStatus.CREATED).body(auditSaved);
    }
}
