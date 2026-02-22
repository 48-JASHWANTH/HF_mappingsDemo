package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Employee;
import org.hartford.mappingsdemo.model.Project;
import org.hartford.mappingsdemo.service.EmployeeService;
import org.hartford.mappingsdemo.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    ProjectService projectService;

    @Autowired
    EmployeeService employeeService;

    @PostMapping
    public Project addProject(@RequestBody Project project) {
        return projectService.addProject(project);
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.findAll();
    }

    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return projectService.findById(id);
    }

    @GetMapping("/{projectId}/employees")
    public List<Employee> getEmployeesByProject(@PathVariable Long projectId) {
        return projectService.getEmployeesByProject(projectId);
    }

    @PostMapping("/{projectId}/employees/{employeeId}")
    public Employee assignEmployeeToProject(@PathVariable Long projectId, @PathVariable Long employeeId) {
        Employee employee = employeeService.findById(employeeId);
        return projectService.assignEmployeeToProject(projectId, employee);
    }
}
