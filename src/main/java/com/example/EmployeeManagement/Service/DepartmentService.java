package com.example.EmployeeManagement.Service;

import com.example.EmployeeManagement.DTO.DepartmentRequest;
import com.example.EmployeeManagement.Entity.Department;
import com.example.EmployeeManagement.Repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    // Get all departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Add a new department
    public Department addDepartment(DepartmentRequest request) {
        Department dept = Department.builder()
                .deptName(request.getDeptName())
                .build();
        return departmentRepository.save(dept);
    }
}