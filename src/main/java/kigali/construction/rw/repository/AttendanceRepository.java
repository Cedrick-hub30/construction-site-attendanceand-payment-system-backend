package kigali.construction.rw.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Attendance;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,UUID> {

    boolean existsByWorker_Id(UUID workerId);

    boolean existsByForeman_Id(UUID foremanId);
}