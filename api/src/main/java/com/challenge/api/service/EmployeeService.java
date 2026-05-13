package com.challenge.api.service;

import com.challenge.api.model.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeModel;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    // in-memory store
    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        seedData();
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getByUuid(UUID uuid) {
        return employees.stream()
                .filter(e -> e.getUuid().equals(uuid))
                .findFirst()
                .orElse(null);
    }

    public Employee create(CreateEmployeeRequest req) {
        EmployeeModel emp = new EmployeeModel();
        emp.setUuid(UUID.randomUUID());
        emp.setFirstName(req.getFirstName());
        emp.setLastName(req.getLastName());
        emp.setFullName(req.getFirstName() + " " + req.getLastName());
        emp.setSalary(req.getSalary());
        emp.setAge(req.getAge());
        emp.setJobTitle(req.getJobTitle());
        emp.setEmail(req.getEmail());
        emp.setContractHireDate(req.getContractHireDate() != null ? req.getContractHireDate() : Instant.now());
        emp.setContractTerminationDate(null);
        employees.add(emp);
        return emp;
    }

    private void seedData() {
        String[][] seed = {
            {"Priyanshu", "Chaudhary", "55000", "30", "Software Engineer", "priyanshu.chaudhary@example.com"},
            {"Akshat", "Uke", "72000", "45", "Senior Developer", "akshat.uke@example.com"},
            {"Carol", "Williams", "61000", "35", "QA Engineer", "carol.williams@example.com"},
            {"David", "Brown", "83000", "40", "Tech Lead", "david.brown@example.com"},
            {"Eva", "Davis", "47000", "28", "Junior Developer", "eva.davis@example.com"},
        };

        for (String[] row : seed) {
            EmployeeModel emp = new EmployeeModel();
            emp.setUuid(UUID.randomUUID());
            emp.setFirstName(row[0]);
            emp.setLastName(row[1]);
            emp.setFullName(row[0] + " " + row[1]);
            emp.setSalary(Integer.parseInt(row[2]));
            emp.setAge(Integer.parseInt(row[3]));
            emp.setJobTitle(row[4]);
            emp.setEmail(row[5]);
            emp.setContractHireDate(Instant.now());
            emp.setContractTerminationDate(null);
            employees.add(emp);
        }
    }
}
