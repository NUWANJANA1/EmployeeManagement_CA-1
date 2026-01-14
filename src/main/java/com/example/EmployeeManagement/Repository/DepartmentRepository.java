package com.example.EmployeeManagement.Repository;

import com.example.EmployeeManagement.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    // Standard CRUD methods are built-in automatically
}