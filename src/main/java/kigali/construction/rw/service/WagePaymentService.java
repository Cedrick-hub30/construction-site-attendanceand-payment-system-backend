package kigali.construction.rw.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.construction.rw.domain.Attendance;
import kigali.construction.rw.domain.AttendanceStatus;
import kigali.construction.rw.domain.WagePayment;
import kigali.construction.rw.repository.AttendanceRepository;
import kigali.construction.rw.repository.WagePaymentRepository;

@Service
public class WagePaymentService {

    @Autowired
    private WagePaymentRepository payRepo;

    @Autowired
    private AttendanceRepository attRepo;

    public String saveWagePayment(WagePayment wagePayment, UUID attendanceId){
        Optional<Attendance> attendance = attRepo.findById(attendanceId);

        if(attendance.isEmpty()){
            return "The attendance with that id does not exist";
        }

        if(attendance.get().getStatus() != AttendanceStatus.CLOCKED_OUT){
            return "Wage payments are only for CLOCKED_OUT attendances";
        }

        wagePayment.setPaidDate(LocalDate.now());
        wagePayment.setAttendance(attendance.get());
        payRepo.save(wagePayment);
        return "Wage payment saved successfully";
    }

    public List<WagePayment> getAllWagePayments(){
        return payRepo.findAll();
    }

    public List<WagePayment> getPaymentsOfWorker(String idNumber){
        return payRepo.findPaymentsOfWorker(idNumber);
    }

    public String deleteWagePayment(UUID id){
        if(!payRepo.existsById(id)){
            return "The wage payment with that id does not exist";
        }

        payRepo.deleteById(id);
        return "Wage payment deleted successfully";
    }
}