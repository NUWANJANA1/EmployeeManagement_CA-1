package com.example.EmployeeManagement.Controller;

import com.example.EmployeeManagement.Entity.EmployeeAudit;
import com.example.EmployeeManagement.Service.EmployeeAuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class Employee_AuditController {

    private final EmployeeAuditService auditService;

    // GET: /api/audit/logs
    // Use this endpoint to see the 'INSERT', 'UPDATE', 'DELETE' logs created by your Triggers
    @GetMapping("/logs")
    public ResponseEntity<List<EmployeeAudit>> getAllAuditLogs() {
        return ResponseEntity.ok(auditService.getAllAudits());
    }
}