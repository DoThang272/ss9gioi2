package re.edu.ss9.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import re.edu.ss9.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByEmail(String email);
}
