package kigali.construction.rw.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kigali.construction.rw.domain.Attendance;
import kigali.construction.rw.domain.AttendanceStatus;
import kigali.construction.rw.domain.Foreman;
import kigali.construction.rw.domain.Worker;
import kigali.construction.rw.repository.AttendanceRepository;
import kigali.construction.rw.repository.ForemanRepository;
import kigali.construction.rw.repository.WagePaymentRepository;
import kigali.construction.rw.repository.WorkerRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attRepo;

    @Autowired
    private WorkerRepository workRepo;

    @Autowired
    private ForemanRepository foreRepo;

    @Autowired
    private WagePaymentRepository payRepo;

    public String saveAttendance(Attendance attendance, UUID workerId, UUID foremanId){
        if(attendance.getAttendanceDate() == null){
            return "Attendance date is required";
        }

        if(attendance.getAttendanceDate().isBefore(LocalDate.now())){
            return "Attendance date cannot be in the past";
        }

        Optional<Worker> worker = workRepo.findById(workerId);

        if(worker.isEmpty()){
            return "The worker with that id does not exist";
        }

        Optional<Foreman> foreman = foreRepo.findById(foremanId);

        if(foreman.isEmpty()){
            return "The foreman with that id does not exist";
        }

        if(attRepo.existsByForeman_IdAndAttendanceDateAndStatusNot(foremanId, attendance.getAttendanceDate(), AttendanceStatus.ABSENT)){
            return "Foreman already has an attendance on that date";
        }

        attendance.setStatus(AttendanceStatus.CLOCKED_IN);
        attendance.setWorker(worker.get());
        attendance.setForeman(foreman.get());
        attRepo.save(attendance);
        return "Attendance saved successfully";
    }

    public List<Attendance> getAllAttendances(){
        return attRepo.findAll();
    }

    public Optional<Attendance> getAttendanceById(UUID id){
        return attRepo.findById(id);
    }

    public String updateAttendance(UUID id, Attendance attendance){
        Optional<Attendance> existingAttendance = attRepo.findById(id);

        if(existingAttendance.isEmpty()){
            return "The attendance with that id does not exist";
        }

        if(attendance.getAttendanceDate() == null){
            return "Attendance date is required";
        }

        Attendance attendanceToUpdate = existingAttendance.get();
        attendanceToUpdate.setAttendanceDate(attendance.getAttendanceDate());
        attendanceToUpdate.setTask(attendance.getTask());

        attRepo.save(attendanceToUpdate);
        return "Attendance updated successfully";
    }

    public String deleteAttendance(UUID id){
        Optional<Attendance> existingAttendance = attRepo.findById(id);

        if(existingAttendance.isEmpty()){
            return "The attendance with that id does not exist";
        }

        if(payRepo.existsByAttendance(existingAttendance.get())){
            return "That attendance has wage payments, delete them first";
        }

        attRepo.deleteById(id);
        return "Attendance deleted successfully";
    }

    public List<Attendance> getAttendancesByStatus(AttendanceStatus status){
        return attRepo.findByStatusOrderByAttendanceDateAsc(status);
    }

    public List<Attendance> getAttendancesBetween(LocalDate start, LocalDate end){
        return attRepo.findByAttendanceDateBetweenOrderByAttendanceDateAsc(start, end);
    }

    public String changeStatus(UUID id, AttendanceStatus newStatus){
        Optional<Attendance> existingAttendance = attRepo.findById(id);

        if(existingAttendance.isEmpty()){
            return "The attendance with that id does not exist";
        }

        Attendance attendance = existingAttendance.get();
        AttendanceStatus currentStatus = attendance.getStatus();

        boolean allowed = false;

        if(currentStatus == AttendanceStatus.CLOCKED_IN){
            if(newStatus == AttendanceStatus.ON_SITE || newStatus == AttendanceStatus.ABSENT){
                allowed = true;
            }
        }else if(currentStatus == AttendanceStatus.ON_SITE){
            if(newStatus == AttendanceStatus.CLOCKED_OUT || newStatus == AttendanceStatus.ABSENT){
                allowed = true;
            }
        }

        if(!allowed){
            return "Cannot change status from " + currentStatus + " to " + newStatus;
        }

        attendance.setStatus(newStatus);
        attRepo.save(attendance);
        return "Attendance status updated successfully";
    }

    public List<Object[]> getAttendanceStatsByStatus(){
        return attRepo.countAttendancesByStatus();
    }

    @Transactional
    public String cancelForemanDay(UUID foremanId, LocalDate date){
        int cancelledCount = attRepo.cancelForemanDay(foremanId, date, AttendanceStatus.ABSENT, AttendanceStatus.CLOCKED_OUT);
        return cancelledCount + " attendances cancelled";
    }

    public Page<Attendance> getAttendancesPage(Pageable pageable){
        return attRepo.findAll(pageable);
    }
}