package com.syedparvez.employeeapi.controller;

import com.syedparvez.employeeapi.dto.ApiResponse;
import com.syedparvez.employeeapi.dto.EmployeeDTO;
import com.syedparvez.employeeapi.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@Slf4j
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeDTO.Summary>>> getAllEmployees() {
        List<EmployeeDTO.Summary> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(
            ApiResponse.success("Employees retrieved successfully", employees)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeDTO.Response>> getEmployeeById(@PathVariable Long id) {
        EmployeeDTO.Response employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(
            ApiResponse.success("Employee retrieved successfully", employee)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeDTO.Response>> createEmployee(
            @Valid @RequestBody EmployeeDTO.Request request) {
        EmployeeDTO.Response created = employeeService.createEmployee(request);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Employee created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeDTO.Response>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO.Request request) {
        EmployeeDTO.Response updated = employeeService.updateEmployee(id, request);
        return ResponseEntity.ok(
            ApiResponse.success("Employee updated successfully", updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(
            ApiResponse.success("Employee deleted successfully", null)
        );
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<ApiResponse<List<EmployeeDTO.Summary>>> getByDepartment(
            @PathVariable String department) {
        List<EmployeeDTO.Summary> employees = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(
            ApiResponse.success("Employees retrieved for department: " + department, employees)
        );
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<EmployeeDTO.Summary>>> searchEmployees(
            @RequestParam String keyword) {
        List<EmployeeDTO.Summary> employees = employeeService.searchEmployees(keyword);
        return ResponseEntity.ok(
            ApiResponse.success("Search results for: " + keyword, employees)
        );
    }
}
