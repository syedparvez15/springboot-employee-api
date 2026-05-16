package com.syedparvez.employeeapi.service;

import com.syedparvez.employeeapi.dto.EmployeeDTO;
import com.syedparvez.employeeapi.exception.DuplicateResourceException;
import com.syedparvez.employeeapi.exception.ResourceNotFoundException;
import com.syedparvez.employeeapi.model.Employee;
import com.syedparvez.employeeapi.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public List<EmployeeDTO.Summary> getAllEmployees() {
        log.info("Fetching all employees");
        return employeeRepository.findAll()
                .stream()
                .map(this::toSummary)
                .collect(Collectors.toList());
    }

    public EmployeeDTO.Response getEmployeeById(Long id) {
        log.info("Fetching employee with id: {}", id);
        Employee employee = findEmployeeById(id);
        return toResponse(employee);
    }

    public EmployeeDTO.Response createEmployee(EmployeeDTO.Request request) {
        log.info("Creating new employee with email: {}", request.getEmail());

        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                "Employee with email '" + request.getEmail() + "' already exists"
            );
        }

        Employee employee = Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .department(request.getDepartment())
                .designation(request.getDesignation())
                .dateOfJoining(request.getDateOfJoining())
                .status(request.getStatus() != null ? request.getStatus() : Employee.EmployeeStatus.ACTIVE)
                .build();

        Employee saved = employeeRepository.save(employee);
        log.info("Employee created with id: {}", saved.getId());
        return toResponse(saved);
    }

    public EmployeeDTO.Response updateEmployee(Long id, EmployeeDTO.Request request) {
        log.info("Updating employee with id: {}", id);
        Employee employee = findEmployeeById(id);

        if (!employee.getEmail().equals(request.getEmail()) &&
            employeeRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                "Email '" + request.getEmail() + "' is already in use"
            );
        }

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setDateOfJoining(request.getDateOfJoining());
        if (request.getStatus() != null) {
            employee.setStatus(request.getStatus());
        }

        Employee updated = employeeRepository.save(employee);
        log.info("Employee updated successfully: {}", id);
        return toResponse(updated);
    }

    public void deleteEmployee(Long id) {
        log.info("Deleting employee with id: {}", id);
        Employee employee = findEmployeeById(id);
        employeeRepository.delete(employee);
        log.info("Employee deleted successfully: {}", id);
    }

    public List<EmployeeDTO.Summary> getEmployeesByDepartment(String department) {
        log.info("Fetching employees in department: {}", department);
        return employeeRepository.findByDepartment(department)
                .stream()
                .map(this::toSummary)
                .collect(Collectors.toList());
    }

    public List<EmployeeDTO.Summary> searchEmployees(String keyword) {
        log.info("Searching employees with keyword: {}", keyword);
        return employeeRepository.searchEmployees(keyword)
                .stream()
                .map(this::toSummary)
                .collect(Collectors.toList());
    }

    private Employee findEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Employee not found with id: " + id
                ));
    }

    private EmployeeDTO.Response toResponse(Employee employee) {
        return EmployeeDTO.Response.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .department(employee.getDepartment())
                .designation(employee.getDesignation())
                .dateOfJoining(employee.getDateOfJoining())
                .status(employee.getStatus())
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }

    private EmployeeDTO.Summary toSummary(Employee employee) {
        return EmployeeDTO.Summary.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .department(employee.getDepartment())
                .designation(employee.getDesignation())
                .status(employee.getStatus())
                .build();
    }
}
