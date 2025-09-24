package com.nithin.service;

//package com.example.employeecrud.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nithin.entity.Employee;
import com.nithin.exception.ResourceNotFoundException;
import com.nithin.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return repo.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        return repo.findById(id)
                   .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    }

    @Override
    public Employee updateEmployee(Integer id, Employee employee) {
        Employee existing = getEmployeeById(id);
        if (employee.getName() != null) existing.setName(employee.getName());
        if (employee.getDepartment() != null) existing.setDepartment(employee.getDepartment());
        if (employee.getSalary() != null) existing.setSalary(employee.getSalary());
        return repo.save(existing);
    }

    @Override
    public void deleteEmployee(Integer id) {
        Employee existing = getEmployeeById(id);
        repo.delete(existing);
    }
}
