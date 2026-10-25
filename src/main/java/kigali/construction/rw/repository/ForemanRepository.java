package kigali.construction.rw.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Foreman;
import kigali.construction.rw.domain.Project;

@Repository
public interface ForemanRepository extends JpaRepository<Foreman,UUID> {

    boolean existsByProject(Project project);

    boolean existsByTrades_Id(UUID tradeId);

    @Query("SELECT f FROM Foreman f JOIN f.trades t WHERE LOWER(t.name) = LOWER(:name)")
    List<Foreman> findForemenByTrade(@Param("name") String name);
}