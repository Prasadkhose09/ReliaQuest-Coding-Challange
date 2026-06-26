package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeEntity;
import java.util.List;
import java.util.UUID;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findByUuid(UUID uuid);

    Employee create(EmployeeEntity employee);
}
