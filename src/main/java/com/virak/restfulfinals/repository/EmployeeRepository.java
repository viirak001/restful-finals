package com.virak.restfulfinals.repository;

import com.virak.restfulfinals.modelEntity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
//    List<Employee> findByFirstNameContainingIgnoreCase(String firstName);
//    List<Employee> findByLastNameContainingIgnoreCase(String lastName);
}
