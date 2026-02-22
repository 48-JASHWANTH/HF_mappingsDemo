package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Employee;
import org.hartford.mappingsdemo.model.Project;
import org.hartford.mappingsdemo.service.EmployeeService;
import org.hartford.mappingsdemo.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @Autowired
    ProjectService projectService;

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeService.addEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.findAll();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.findById(id);
    }

    @PostMapping("/{employeeId}/projects/{projectId}")
    public Employee assignProjectToEmployee(@PathVariable Long employeeId, @PathVariable Long projectId) {
        Project project = projectService.findById(projectId);
        return employeeService.assignProject(employeeId, project);
    }

    @GetMapping("/{employeeId}/projects")
    public List<Project> getProjectsByEmployee(@PathVariable Long employeeId) {
        return employeeService.findProjectsByEmployee(employeeId);
    }
}
