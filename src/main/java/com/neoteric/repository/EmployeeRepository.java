package com.neoteric.repository;

import com.neoteric.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    List<Employee> findByDepartment(String department);
    List<Employee>findByNameContaining(String name);
}
