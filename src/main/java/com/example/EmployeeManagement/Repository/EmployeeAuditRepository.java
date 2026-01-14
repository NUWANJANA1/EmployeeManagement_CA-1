package com.example.EmployeeManagement.Repository;

import com.example.EmployeeManagement.Entity.EmployeeAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeAuditRepository extends JpaRepository<EmployeeAudit, Integer> {
    // Standard CRUD methods (like findAll) are built-in automatically
}