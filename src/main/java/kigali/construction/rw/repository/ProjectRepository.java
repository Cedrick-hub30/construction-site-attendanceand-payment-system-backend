package kigali.construction.rw.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project,UUID> {

    Optional<Project> findByProjectNumber(int projectNumber);
}