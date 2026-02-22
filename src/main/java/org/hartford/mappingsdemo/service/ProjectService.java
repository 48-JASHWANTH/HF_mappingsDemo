package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Employee;
import org.hartford.mappingsdemo.model.Project;
import org.hartford.mappingsdemo.repository.EmployeeRepository;
import org.hartford.mappingsdemo.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    @Autowired
    ProjectRepository projectRepo;

    @Autowired
    EmployeeRepository employeeRepo;

    public Project addProject(Project project) {
        return projectRepo.save(project);
    }

    public List<Project> findAll() {
        return projectRepo.findAll();
    }

    public Project findById(Long id) {
        return projectRepo.findById(id).orElse(null);
    }

    public List<Employee> getEmployeesByProject(Long projectId) {
        Project project = projectRepo.findById(projectId).orElse(null);
        if (project == null) return null;
        return project.getEmployees();
    }

    public Employee assignEmployeeToProject(Long projectId, Employee employee) {
        Project project = projectRepo.findById(projectId).orElse(null);
        if (project == null) return null;
        project.getEmployees().add(employee);
        projectRepo.save(project);
        return employee;
    }
}
