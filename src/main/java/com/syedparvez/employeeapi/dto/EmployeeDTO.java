package com.syedparvez.employeeapi.dto;

import com.syedparvez.employeeapi.model.Employee;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class EmployeeDTO {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {

        @NotBlank(message = "First name is required")
        private String firstName;

        @NotBlank(message = "Last name is required")
        private String lastName;

        @Email(message = "Please provide a valid email address")
        @NotBlank(message = "Email is required")
        private String email;

        @NotBlank(message = "Department is required")
        private String department;

        @NotBlank(message = "Designation is required")
        private String designation;

        private LocalDate dateOfJoining;

        private Employee.EmployeeStatus status;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {
        private Long id;
        private String firstName;
        private String lastName;
        private String email;
        private String department;
        private String designation;
        private LocalDate dateOfJoining;
        private Employee.EmployeeStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Summary {
        private Long id;
        private String firstName;
        private String lastName;
        private String email;
        private String department;
        private String designation;
        private Employee.EmployeeStatus status;
    }
}
