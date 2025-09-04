package com.luv2code.springboot.cruddemo.controller;

import com.luv2code.springboot.cruddemo.entity.Employee;
import com.luv2code.springboot.cruddemo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private EmployeeService  employeeService;


    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee> findAll() {
        return employeeService.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId) {

        Employee employee = employeeService.findById(employeeId);

        if(employee == null) {
            throw new RuntimeException("employee with id " + employeeId + " not found");
        }

        return employee;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee employee) {

        // If you pass a non-zero id, Hibernate/JPA might think you are updating an existing employee
        // By setting id=0 (or null), you make sure JPA treats it as a new record.
        // If id == 0 (or null), JPA will run an INSERT query.
        // If id != 0 and exists, JPA will run an UPDATE query.
        employee.setId(0);

        Employee dbEmployee = employeeService.save(employee);

        return dbEmployee;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee) {

        Employee x = employeeService.findById(employee.getId());

        if(x == null) {
            throw new RuntimeException("employee with id " + employee.getId() + " not found");
        }

        Employee dbEmployee = employeeService.save(employee);
        return dbEmployee;
    }

    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId) {

        Employee employee = employeeService.findById(employeeId);

        if(employee == null) {
            throw new RuntimeException("employee with id " + employeeId + " not found");
        }

        employeeService.deleteById(employeeId);

        return "employee with id " + employeeId + " deleted";
    }
}
