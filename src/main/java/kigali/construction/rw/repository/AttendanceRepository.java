package kigali.construction.rw.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    @Query("SELECT a.status, COUNT(a) FROM Attendance a GROUP BY a.status ORDER BY COUNT(a) DESC")
    List<Object[]> countAttendancesByStatus();

    @Modifying
    @Query("UPDATE Attendance a SET a.status = :absent WHERE a.foreman.id = :foremanId AND a.attendanceDate = :date AND a.status <> :clockedOut AND a.status <> :absent")
    int cancelForemanDay(@Param("foremanId") UUID foremanId,
                         @Param("date") LocalDate date,
                         @Param("absent") AttendanceStatus absent,
                         @Param("clockedOut") AttendanceStatus clockedOut);

    long countByAttendanceDate(LocalDate attendanceDate);

    long countByStatus(AttendanceStatus status);

    Page<Attendance> findAll(Pageable pageable);
}