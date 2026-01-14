package com.example.EmployeeManagement.Controller;

import com.example.EmployeeManagement.DTO.DepartmentRequest;
import com.example.EmployeeManagement.Entity.Department;
import com.example.EmployeeManagement.Service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    // GET: /api/department/all
    @GetMapping("/all")
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    // POST: /api/department/add
    @PostMapping("/add")
    public ResponseEntity<Department> addDepartment(@RequestBody DepartmentRequest request) {
        return ResponseEntity.ok(departmentService.addDepartment(request));
    }
}