package com.example.EmployeeManagement.Service;

import com.example.EmployeeManagement.Entity.EmployeeAudit;
import com.example.EmployeeManagement.Repository.EmployeeAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeAuditService {

    private final EmployeeAuditRepository auditRepository;

    // Get all audit logs (to see the history of triggers)
    public List<EmployeeAudit> getAllAudits() {
        return auditRepository.findAll();
    }
}