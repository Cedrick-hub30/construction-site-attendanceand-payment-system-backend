package kigali.construction.rw.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Worker;

@Repository
public interface WorkerRepository extends JpaRepository<Worker,UUID> {

    Optional<Worker> findByIdNumber(String idNumber);

    List<Worker> findByLastNameIgnoreCaseOrderByFirstNameAsc(String lastName);

    @Query("SELECT DISTINCT a.worker FROM Attendance a WHERE a.foreman.id = :foremanId")
    List<Worker> findWorkersOfForeman(@Param("foremanId") UUID foremanId);
}