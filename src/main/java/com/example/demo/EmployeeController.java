package com.example.demo;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;


    @GetMapping
    public List<Employee> list() {
        return service.listAll();
    }


    @GetMapping("/{id}")
    public Employee get(@PathVariable Integer id) {
        return service.searchEmployee(id);
    }


    @PostMapping
    public void add(@RequestBody Employee employee) {
        service.addEmployee(employee);
    }


    @PutMapping("/{id}")
    public void update(@RequestBody Employee employee, @PathVariable Integer id) {
        employee.setId(id);
        service.addEmployee(employee);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteEmployee(id);
    }
}