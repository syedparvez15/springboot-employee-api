package com.syedparvez.employeeapi.config;

import com.syedparvez.employeeapi.model.Employee;
import com.syedparvez.employeeapi.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(EmployeeRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                log.info("Seeding sample employee data...");

                repository.save(Employee.builder()
                    .firstName("Arjun").lastName("Sharma")
                    .email("arjun.sharma@company.com")
                    .department("Engineering").designation("Senior Software Developer")
                    .dateOfJoining(LocalDate.of(2020, 3, 15))
                    .status(Employee.EmployeeStatus.ACTIVE).build());

                repository.save(Employee.builder()
                    .firstName("Priya").lastName("Reddy")
                    .email("priya.reddy@company.com")
                    .department("Engineering").designation("Software Developer")
                    .dateOfJoining(LocalDate.of(2021, 7, 1))
                    .status(Employee.EmployeeStatus.ACTIVE).build());

                repository.save(Employee.builder()
                    .firstName("Kiran").lastName("Patel")
                    .email("kiran.patel@company.com")
                    .department("QA").designation("QA Engineer")
                    .dateOfJoining(LocalDate.of(2019, 11, 20))
                    .status(Employee.EmployeeStatus.ACTIVE).build());

                repository.save(Employee.builder()
                    .firstName("Sneha").lastName("Iyer")
                    .email("sneha.iyer@company.com")
                    .department("DevOps").designation("DevOps Engineer")
                    .dateOfJoining(LocalDate.of(2022, 1, 10))
                    .status(Employee.EmployeeStatus.ON_LEAVE).build());

                log.info("Sample data seeded successfully — {} employees created", repository.count());
            }
        };
    }
}
