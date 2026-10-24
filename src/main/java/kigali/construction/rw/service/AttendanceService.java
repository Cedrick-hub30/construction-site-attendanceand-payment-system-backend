package kigali.construction.rw.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.construction.rw.domain.Attendance;
import kigali.construction.rw.domain.AttendanceStatus;
import kigali.construction.rw.domain.Foreman;
import kigali.construction.rw.domain.Worker;
import kigali.construction.rw.repository.AttendanceRepository;
import kigali.construction.rw.repository.ForemanRepository;
import kigali.construction.rw.repository.WorkerRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attRepo;

    @Autowired
    private WorkerRepository workRepo;

    @Autowired
    private ForemanRepository foreRepo;

    public String saveAttendance(Attendance attendance, UUID workerId, UUID foremanId){
        if(attendance.getAttendanceDate() == null){
            return "Attendance date is required";
        }

        Optional<Worker> worker = workRepo.findById(workerId);

        if(worker.isEmpty()){
            return "The worker with that id does not exist";
        }

        Optional<Foreman> foreman = foreRepo.findById(foremanId);

        if(foreman.isEmpty()){
            return "The foreman with that id does not exist";
        }

        if(attendance.getStatus() == null){
            attendance.setStatus(AttendanceStatus.CLOCKED_IN);
        }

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

        if(attendance.getStatus() != null){
            attendanceToUpdate.setStatus(attendance.getStatus());
        }

        attRepo.save(attendanceToUpdate);
        return "Attendance updated successfully";
    }

    public String deleteAttendance(UUID id){
        if(!attRepo.existsById(id)){
            return "The attendance with that id does not exist";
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
}