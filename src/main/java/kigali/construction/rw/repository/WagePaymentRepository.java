package kigali.construction.rw.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Attendance;
import kigali.construction.rw.domain.WagePayment;

@Repository
public interface WagePaymentRepository extends JpaRepository<WagePayment,UUID> {

    boolean existsByAttendance(Attendance attendance);

    @Query("SELECT d FROM WagePayment d WHERE d.attendance.worker.idNumber = :idNumber ORDER BY d.paidDate DESC")
    List<WagePayment> findPaymentsOfWorker(@Param("idNumber") String idNumber);
}