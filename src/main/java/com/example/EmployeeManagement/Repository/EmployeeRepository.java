package com.example.EmployeeManagement.Repository;

import com.example.EmployeeManagement.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // Custom query to find the highest current ID
    // We need this for the "Manual ID Generation" logic in the Service
    @Query("SELECT MAX(e.empId) FROM Employee e")
    Integer findMaxId();
}