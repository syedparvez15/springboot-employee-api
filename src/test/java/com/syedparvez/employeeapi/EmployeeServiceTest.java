package com.syedparvez.employeeapi;

import com.syedparvez.employeeapi.dto.EmployeeDTO;
import com.syedparvez.employeeapi.exception.DuplicateResourceException;
import com.syedparvez.employeeapi.exception.ResourceNotFoundException;
import com.syedparvez.employeeapi.model.Employee;
import com.syedparvez.employeeapi.repository.EmployeeRepository;
import com.syedparvez.employeeapi.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("EmployeeService Unit Tests")
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee sampleEmployee;
    private EmployeeDTO.Request sampleRequest;

    @BeforeEach
    void setUp() {
        sampleEmployee = Employee.builder()
            .id(1L)
            .firstName("Syed")
            .lastName("Parvez")
            .email("syed.parvez@company.com")
            .department("Engineering")
            .designation("Senior Software Developer")
            .dateOfJoining(LocalDate.of(2020, 1, 1))
            .status(Employee.EmployeeStatus.ACTIVE)
            .build();

        sampleRequest = EmployeeDTO.Request.builder()
            .firstName("Syed")
            .lastName("Parvez")
            .email("syed.parvez@company.com")
            .department("Engineering")
            .designation("Senior Software Developer")
            .dateOfJoining(LocalDate.of(2020, 1, 1))
            .build();
    }

    @Test
    @DisplayName("Should return all employees")
    void getAllEmployees_shouldReturnAllEmployees() {
        when(employeeRepository.findAll()).thenReturn(List.of(sampleEmployee));
        List<EmployeeDTO.Summary> result = employeeService.getAllEmployees();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getEmail()).isEqualTo("syed.parvez@company.com");
    }

    @Test
    @DisplayName("Should return employee by id")
    void getEmployeeById_shouldReturnEmployee() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        EmployeeDTO.Response result = employeeService.getEmployeeById(1L);
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getFirstName()).isEqualTo("Syed");
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when employee not found")
    void getEmployeeById_shouldThrowWhenNotFound() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> employeeService.getEmployeeById(99L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Employee not found with id: 99");
    }

    @Test
    @DisplayName("Should create employee successfully")
    void createEmployee_shouldCreateSuccessfully() {
        when(employeeRepository.existsByEmail(any())).thenReturn(false);
        when(employeeRepository.save(any(Employee.class))).thenReturn(sampleEmployee);

        EmployeeDTO.Response result = employeeService.createEmployee(sampleRequest);
        assertThat(result.getEmail()).isEqualTo("syed.parvez@company.com");
        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    @DisplayName("Should throw DuplicateResourceException when email exists")
    void createEmployee_shouldThrowWhenEmailExists() {
        when(employeeRepository.existsByEmail(sampleRequest.getEmail())).thenReturn(true);
        assertThatThrownBy(() -> employeeService.createEmployee(sampleRequest))
            .isInstanceOf(DuplicateResourceException.class)
            .hasMessageContaining("already exists");
    }

    @Test
    @DisplayName("Should delete employee successfully")
    void deleteEmployee_shouldDeleteSuccessfully() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        doNothing().when(employeeRepository).delete(any(Employee.class));
        employeeService.deleteEmployee(1L);
        verify(employeeRepository, times(1)).delete(sampleEmployee);
    }
}
