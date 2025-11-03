package com.neosoft.com.NPlusOneIssueApp.service;

import com.neosoft.com.NPlusOneIssueApp.entity.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> getAllDepartments();
    Department saveDepartment(Department department);
    List<Department> getDepartments();
}
