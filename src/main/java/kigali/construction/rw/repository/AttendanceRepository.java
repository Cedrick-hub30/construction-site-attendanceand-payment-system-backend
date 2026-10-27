package kigali.construction.rw.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Attendance;
import kigali.construction.rw.domain.AttendanceStatus;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,UUID> {

    boolean existsByWorker_Id(UUID workerId);

    boolean existsByForeman_Id(UUID foremanId);

    List<Attendance> findByStatusOrderByAttendanceDateAsc(AttendanceStatus status);

    List<Attendance> findByAttendanceDateBetweenOrderByAttendanceDateAsc(LocalDate start, LocalDate end);

    boolean existsByForeman_IdAndAttendanceDateAndStatusNot(UUID foremanId, LocalDate attendanceDate, AttendanceStatus status);
}