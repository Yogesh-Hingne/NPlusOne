package com.neosoft.com.NPlusOneIssueApp.service;

import com.neosoft.com.NPlusOneIssueApp.entity.Department;
import com.neosoft.com.NPlusOneIssueApp.repo.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepo departmentRepo;

    @Override
    public List<Department> getAllDepartments() {

      List<Department> departments=  departmentRepo.findAllWithEmployees();

      for(Department department:departments){
          System.out.println(department);
      }
      return departments;
    }
    @Override
    public List<Department> getDepartments() {
        List<Department> departments= departmentRepo.findAll();
        for(Department department:departments) {
            System.out.println(departments);
        }
        return departments;
    }

    @Override
    public Department saveDepartment(Department department) {
        return departmentRepo.save(department);
    }
}
