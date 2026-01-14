package com.example.EmployeeManagement.Service;

import com.example.EmployeeManagement.DTO.EmployeeRequest;
import com.example.EmployeeManagement.Entity.Department;
import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Repository.EmployeeRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @PersistenceContext
    private EntityManager entityManager;

    // 1. Get All Employees (Uses Stored Procedure 'GetAllEmployees')
    @Transactional
    @SuppressWarnings("unchecked")
    public List<Employee> getAllEmployees() {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("GetAllEmployees", Employee.class);
        return query.getResultList();
    }

    // 2. Get Employee By ID (Uses Stored Procedure 'GetEmployeesByID')
    @Transactional
    public Employee getEmployeeById(int id) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("GetEmployeesByID", Employee.class);
        query.registerStoredProcedureParameter("p_emp_id", Integer.class, ParameterMode.IN);
        query.setParameter("p_emp_id", id);
        return (Employee) query.getSingleResult();
    }

    // 3. Count By Department (Uses Stored Procedure 'CountEmployeesByDept')
    public int countEmployeesByDepartment(int deptId) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("CountEmployeesByDept");
        query.registerStoredProcedureParameter("p_dept_id", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_total_count", Integer.class, ParameterMode.OUT);
        query.setParameter("p_dept_id", deptId);
        query.execute();
        return (Integer) query.getOutputParameterValue("p_total_count");
    }

    // 4. Add Employee (Uses Repository.save + Manual ID Logic)
    // This triggers your 'log_emp_insert' SQL trigger automatically
    @Transactional
    public String addEmployee(EmployeeRequest request) {
        if (request == null || request.getDeptId() == null) {
            throw new IllegalArgumentException("deptId is required");
        }

        // Manual ID Generation
        Integer maxId = employeeRepository.findMaxId();
        int nextId = (maxId == null) ? 1 : maxId + 1;

        Department dept = Department.builder().deptId(request.getDeptId()).build();

        Employee emp = Employee.builder()
                .empId(nextId)
                .empName(request.getEmpName())
                .department(dept)
                .salary(request.getSalary())
                .email(request.getEmail())
                .city(request.getCity())
                .build();

        employeeRepository.save(emp);
        return "Employee added successfully";
    }

    // 5. Update Employee (Uses Repository.save)
    // This triggers your 'log_emp_update' SQL trigger automatically
    @Transactional
    public Employee updateEmployee(int id, EmployeeRequest request) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (request != null) {
            if (request.getEmpName() != null) existing.setEmpName(request.getEmpName());
            if (request.getSalary() != null) existing.setSalary(request.getSalary());
            if (request.getEmail() != null) existing.setEmail(request.getEmail());
            if (request.getCity() != null) existing.setCity(request.getCity());
            if (request.getDeptId() != null) {
                Department dept = Department.builder().deptId(request.getDeptId()).build();
                existing.setDepartment(dept);
            }
        }
        return employeeRepository.save(existing);
    }

    // 6. Delete Employee (Uses Repository.delete)
    // This triggers your 'log_emp_delete' SQL trigger automatically
    @Transactional
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}