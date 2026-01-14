package com.example.EmployeeManagement.Controller;

import com.example.EmployeeManagement.DTO.EmployeeRequest;
import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // GET: /api/employee/get-all
    @GetMapping("/get-all")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // GET: /api/employee/get-by-id/{id}
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    // POST: /api/employee/add
    @PostMapping("/add")
    public ResponseEntity<String> addEmployee(@RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.addEmployee(request));
    }

    // PUT: /api/employee/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
    }

    // DELETE: /api/employee/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }

    // GET: /api/employee/count-by-department/{deptId}
    @GetMapping("/count-by-department/{deptId}")
    public ResponseEntity<Integer> countEmployeesByDept(@PathVariable int deptId) {
        return ResponseEntity.ok(employeeService.countEmployeesByDepartment(deptId));
    }
}