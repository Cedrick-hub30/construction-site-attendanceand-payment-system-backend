package kigali.construction.rw.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kigali.construction.rw.domain.Attendance;
import kigali.construction.rw.domain.AttendanceStatus;
import kigali.construction.rw.service.AttendanceService;

@RestController
@RequestMapping (value="/api/attendances")
public class AttendanceController {

    @Autowired
    private AttendanceService attServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveAttendance(@RequestBody Attendance attendance, @RequestParam UUID workerId, @RequestParam UUID foremanId){
        String returnedMessage = attServe.saveAttendance(attendance, workerId, foremanId);

        if(returnedMessage.equals("Attendance saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else if(returnedMessage.equals("Attendance date is required") || returnedMessage.equals("Attendance date cannot be in the past")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }else if(returnedMessage.equals("Foreman already has an attendance on that date")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllAttendances(){
        List<Attendance> attendances = attServe.getAllAttendances();
        return new ResponseEntity<>(attendances, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getAttendanceById(@PathVariable UUID id){
        Optional<Attendance> attendance = attServe.getAttendanceById(id);

        if(attendance.isPresent()){
            return new ResponseEntity<>(attendance.get(), HttpStatus.OK);
        }else{
            return new ResponseEntity<>("The attendance with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateAttendance(@PathVariable UUID id, @RequestBody Attendance attendance){
        String returnedMessage = attServe.updateAttendance(id, attendance);

        if(returnedMessage.equals("Attendance updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("Attendance date is required")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteAttendance(@PathVariable UUID id){
        String returnedMessage = attServe.deleteAttendance(id);

        if(returnedMessage.equals("Attendance deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The attendance with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/by-status")
    public ResponseEntity<?> getAttendancesByStatus(@RequestParam AttendanceStatus status){
        List<Attendance> attendances = attServe.getAttendancesByStatus(status);
        return new ResponseEntity<>(attendances, HttpStatus.OK);
    }

    @GetMapping(value = "/between")
    public ResponseEntity<?> getAttendancesBetween(@RequestParam String start, @RequestParam String end){
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);
        List<Attendance> attendances = attServe.getAttendancesBetween(startDate, endDate);
        return new ResponseEntity<>(attendances, HttpStatus.OK);
    }

    @PatchMapping(value = "/{id}/status")
    public ResponseEntity<?> changeStatus(@PathVariable UUID id, @RequestParam AttendanceStatus status){
        String returnedMessage = attServe.changeStatus(id, status);

        if(returnedMessage.equals("Attendance status updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The attendance with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/stats/by-status")
    public ResponseEntity<?> getAttendanceStatsByStatus(){
        List<Object[]> stats = attServe.getAttendanceStatsByStatus();
        return new ResponseEntity<>(stats, HttpStatus.OK);
    }

    @PatchMapping(value = "/cancel-day")
    public ResponseEntity<?> cancelForemanDay(@RequestParam UUID foremanId, @RequestParam String date){
        LocalDate day = LocalDate.parse(date);
        String returnedMessage = attServe.cancelForemanDay(foremanId, day);
        return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
    }

    @GetMapping(value = "/page")
    public ResponseEntity<?> getAttendancesPage(@RequestParam int page, @RequestParam int size, @RequestParam String sort){
        String[] sortParts = sort.split(",");
        Sort.Direction direction = Sort.Direction.fromString(sortParts[1]);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortParts[0]));
        Page<Attendance> attendances = attServe.getAttendancesPage(pageable);
        return new ResponseEntity<>(attendances, HttpStatus.OK);
    }
}