package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        Employee e1 = new EmployeeImpl();
        e1.setUuid(UUID.randomUUID());
        e1.setFirstName("Steve");
        e1.setLastName("Jackson");
        e1.setFullName("Steve Jackson");
        e1.setSalary(50000);
        e1.setAge(25);

        Employee e2 = new EmployeeImpl();
        e2.setUuid(UUID.randomUUID());
        e2.setFirstName("Karl");
        e2.setLastName("Watson");
        e2.setFullName("Karl Watson");
        e2.setSalary(60000);
        e2.setAge(28);

        employees.add(e1);
        employees.add(e2);
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        return employees.stream()
                .filter(emp -> emp.getUuid().equals(uuid))
                .findFirst()
                .orElse(null);
    }

    public Employee createEmployee(Employee employee) {

        if (employee.getFirstName() == null || employee.getLastName() == null) {
        throw new IllegalArgumentException("Invalid employee data");
}
        employee.setUuid(UUID.randomUUID());
        employees.add(employee);
        return employee;
    }
}
