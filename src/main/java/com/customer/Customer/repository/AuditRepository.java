package com.customer.Customer.repository;

import com.customer.Customer.entity.Audit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@Repository
public interface AuditRepository extends JpaRepository<Audit,Long> {


}
