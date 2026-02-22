package org.hartford.mappingsdemo.repository;

import org.hartford.mappingsdemo.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
