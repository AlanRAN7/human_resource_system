package com.human.resource.hr.services;

import com.human.resource.hr.models.EmployeeModel;
import com.human.resource.hr.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    @Override
    public EmployeeModel createEmployee(EmployeeModel employeeModel) {
        return employeeRepository.save(employeeModel);
    }

    @Override
    public List<EmployeeModel> getAll() {
        return employeeRepository.findAll();
    }

    @Override
    public EmployeeModel getById(String id) {
        return employeeRepository.
    }

    @Override
    public EmployeeModel update(String id, EmployeeModel employeeModel) {
        return null;
    }

    @Override
    public void delete(String id) {

    }
}
