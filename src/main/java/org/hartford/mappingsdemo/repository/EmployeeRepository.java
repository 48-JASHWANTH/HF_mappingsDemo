package org.hartford.mappingsdemo.repository;

import org.hartford.mappingsdemo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
