package kigali.construction.rw.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Foreman;
import kigali.construction.rw.domain.Project;

@Repository
public interface ForemanRepository extends JpaRepository<Foreman,UUID> {

    boolean existsByProject(Project project);

    boolean existsByTrades_Id(UUID tradeId);
}