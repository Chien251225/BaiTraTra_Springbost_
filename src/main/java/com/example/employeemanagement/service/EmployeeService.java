package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepo;

    @Autowired
    private DepartmentRepository departmentRepo;

    // 1. Tạo mới nhân viên theo phòng ban
    public Employee createEmployee(Employee employee, Long departmentId) {
        Department dept = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        employee.setDepartment(dept);
        Employee saved = employeeRepo.save(employee);

        dept.setEmployeeCount(dept.getEmployeeCount() + 1);
        departmentRepo.save(dept);

        return saved;
    }

    // 2. Cập nhật thông tin nhân viên
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existing.setName(employee.getName());
        existing.setDob(employee.getDob());
        existing.setAddress(employee.getAddress());
        return employeeRepo.save(existing);
    }

    // 3. Tìm kiếm + phân trang + sắp xếp
    public Page<Employee> searchEmployees(String keyword, Pageable pageable) {
        return employeeRepo.findByNameContainingIgnoreCaseOrAddressContainingIgnoreCaseOrDepartment_NameContainingIgnoreCase(
                keyword, keyword, keyword, pageable);
    }

    // 4. Inactive nhân viên
    public Employee inactiveEmployee(Long id) {
        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        emp.setActive(false);
        return employeeRepo.save(emp);
    }
}
