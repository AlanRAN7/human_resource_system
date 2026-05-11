package com.human.resource.hr.repository;

import com.human.resource.hr.models.EmployeeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeModel, String> {

    Optional<EmployeeModel> findById(String id);

}
