package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Employee;
import org.hartford.mappingsdemo.model.Project;
import org.hartford.mappingsdemo.repository.EmployeeRepository;
import org.hartford.mappingsdemo.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepo;

    @Autowired
    ProjectRepository projectRepo;

    public List<Employee> findAll() {
        return employeeRepo.findAll();
    }

    public Employee findById(Long id) {
        return employeeRepo.findById(id).orElse(null);
    }

    public Employee addEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    public Employee assignProject(Long employeeId, Project project) {
        Employee employee = employeeRepo.findById(employeeId).orElse(null);
        if (employee == null) return null;
        project.getEmployees().add(employee);
        projectRepo.save(project);
        return employee;
    }

    public List<Project> findProjectsByEmployee(Long employeeId) {
        Employee employee = employeeRepo.findById(employeeId).orElse(null);
        if (employee == null) return null;
        return employee.getProjects();
    }
}
