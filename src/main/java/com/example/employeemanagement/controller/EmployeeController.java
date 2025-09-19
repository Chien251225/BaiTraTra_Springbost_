package com.example.employeemanagement.controller;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // 1. Tạo mới nhân viên theo phòng ban
    @PostMapping("/{deptId}")
    public Employee createEmployee(@RequestBody Employee emp, @PathVariable Long deptId) {
        return service.createEmployee(emp, deptId);
    }

    // 2. Cập nhật nhân viên
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee emp) {
        return service.updateEmployee(id, emp);
    }

    // 3. Tìm kiếm nhân viên
    @GetMapping("/search")
    public Page<Employee> search(@RequestParam String keyword,
                                 @RequestParam int page,
                                 @RequestParam int size) {
        return service.searchEmployees(keyword,
                PageRequest.of(page, size, Sort.by("joinDate").ascending()));
    }

    // 4. Inactive nhân viên
    @PutMapping("/inactive/{id}")
    public Employee inactiveEmployee(@PathVariable Long id) {
        return service.inactiveEmployee(id);
    }
}
