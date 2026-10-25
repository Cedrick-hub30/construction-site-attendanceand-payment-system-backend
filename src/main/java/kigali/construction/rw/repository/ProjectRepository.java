package kigali.construction.rw.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project,UUID> {

    Optional<Project> findByProjectNumber(int projectNumber);

    @Query("SELECT p FROM Project p WHERE NOT EXISTS (SELECT f FROM Foreman f WHERE f.project = p) ORDER BY p.projectNumber ASC")
    List<Project> findFreeProjects();
}