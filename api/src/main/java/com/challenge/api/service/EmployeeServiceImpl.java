package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeEntity;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final Map<UUID, EmployeeEntity> store = new LinkedHashMap<>();

    public EmployeeServiceImpl() {
        seedMockData();
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Employee findByUuid(UUID uuid) {
        EmployeeEntity employee = store.get(uuid);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found");
        }
        return employee;
    }

    @Override
    public Employee create(EmployeeEntity employee) {
        if (employee.getFirstName() == null || employee.getLastName() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First name and last name are required");
        }
        employee.setUuid(UUID.randomUUID());
        employee.setFullName(employee.getFirstName() + " " + employee.getLastName());
        if (employee.getContractHireDate() == null) {
            employee.setContractHireDate(Instant.now());
        }
        store.put(employee.getUuid(), employee);
        return employee;
    }

    private void seedMockData() {
        EmployeeEntity emp1 = new EmployeeEntity();
        emp1.setUuid(UUID.fromString("a1b2c3d4-e5f6-7890-abcd-ef1234567890"));
        emp1.setFirstName("Ravi");
        emp1.setLastName("Kumar");
        emp1.setFullName("Ravi Kumar");
        emp1.setSalary(75000);
        emp1.setAge(28);
        emp1.setJobTitle("Software Engineer");
        emp1.setEmail("ravikumar@gmail.com");
        emp1.setContractHireDate(Instant.parse("2023-03-15T09:00:00Z"));
        store.put(emp1.getUuid(), emp1);

        EmployeeEntity emp2 = new EmployeeEntity();
        emp2.setUuid(UUID.fromString("b2c3d4e5-f6a7-8901-bcde-f12345678901"));
        emp2.setFirstName("Priya");
        emp2.setLastName("Sharma");
        emp2.setFullName("Priya Sharma");
        emp2.setSalary(82000);
        emp2.setAge(32);
        emp2.setJobTitle("Senior Developer");
        emp2.setEmail("priyasharma@gmail.com");
        emp2.setContractHireDate(Instant.parse("2021-07-01T09:00:00Z"));
        store.put(emp2.getUuid(), emp2);

        EmployeeEntity emp3 = new EmployeeEntity();
        emp3.setUuid(UUID.fromString("c3d4e5f6-a7b8-9012-cdef-123456789012"));
        emp3.setFirstName("Amit");
        emp3.setLastName("Patel");
        emp3.setFullName("Amit Patel");
        emp3.setSalary(68000);
        emp3.setAge(25);
        emp3.setJobTitle("Junior Developer");
        emp3.setEmail("amitpatel@gmail.com");
        emp3.setContractHireDate(Instant.parse("2024-01-10T09:00:00Z"));
        store.put(emp3.getUuid(), emp3);
    }
}
