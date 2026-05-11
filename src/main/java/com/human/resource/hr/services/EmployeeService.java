package com.human.resource.hr.services;

import com.human.resource.hr.models.EmployeeModel;
import org.springframework.stereotype.Service;

import java.util.List;

public interface EmployeeService {
    EmployeeModel createEmployee(EmployeeModel employeeModel);
    List<EmployeeModel> getAll();
    EmployeeModel getById(String id);
    EmployeeModel update(String id, EmployeeModel employeeModel);
    void delete(String id);
}
