package com.example.session02.controller;

import com.example.session02.model.dto.EmployeeFilter;
import com.example.session02.model.entity.Employee;
import com.example.session02.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // 1. Lấy danh sách nhân viên
    // GET /api/employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // 2. Lấy chi tiết nhân viên theo ID dùng @PathVariable
    //    GET /api/employees/1
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        Employee employee = employeeService.getEmployeeById(id);
        if (employee != null) {
            return ResponseEntity.ok(employee); // 200 OK
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }


    // 3. Tìm kiếm nhân viên theo tên
    // GET /api/employees/search?name=Tuan
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployee(@RequestParam String name) {
        return ResponseEntity.ok(employeeService.searchByName(name));
    }
    // 4. Tìm kiếm nhân viên theo tên và phòng ban
    // URL: /api/employees/filter?name=A&department=IT
    @GetMapping("/filter")
    public ResponseEntity<String> filterEmployee(@ModelAttribute EmployeeFilter filter) {
        // Nhận dữ liệu
        return ResponseEntity.ok("Đang lọc theo tên: " + filter.getName() +
                " và phòng ban: " + filter.getDepartment());
    }
}
