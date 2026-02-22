package com.example.demo;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;


    public Employee searchEmployee(Integer id) {
        return repo.findById(id).get();
    }


    public void addEmployee(Employee employee) {
        repo.save(employee);
    }


    public List<Employee> listAll() {
        return repo.findAll();
    }


    public void deleteEmployee(Integer id) {
        repo.deleteById(id);
    }
}