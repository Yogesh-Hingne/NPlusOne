package com.neosoft.com.NPlusOneIssueApp.controller;

import com.neosoft.com.NPlusOneIssueApp.entity.Department;
import com.neosoft.com.NPlusOneIssueApp.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/noNPlusOne")
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }
    @GetMapping("/nPlusOne")
    public List<Department> getDepartments() {
        return departmentService.getDepartments();
    }

    @PostMapping("/")
    public Department saveDepartment(@RequestBody Department department) {
        return departmentService.saveDepartment(department);
    }
}
