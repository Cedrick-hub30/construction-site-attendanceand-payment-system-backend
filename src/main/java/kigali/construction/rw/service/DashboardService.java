package kigali.construction.rw.service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.construction.rw.domain.AttendanceStatus;
import kigali.construction.rw.repository.AttendanceRepository;
import kigali.construction.rw.repository.ForemanRepository;
import kigali.construction.rw.repository.ProjectRepository;
import kigali.construction.rw.repository.WagePaymentRepository;
import kigali.construction.rw.repository.WorkerRepository;

@Service
public class DashboardService {

    @Autowired
    private WorkerRepository workRepo;

    @Autowired
    private ForemanRepository foreRepo;

    @Autowired
    private ProjectRepository projRepo;

    @Autowired
    private AttendanceRepository attRepo;

    @Autowired
    private WagePaymentRepository payRepo;

    public Map<String, Long> getSummary(){
        Map<String, Long> summary = new LinkedHashMap<>();

        summary.put("workers", workRepo.count());
        summary.put("foremen", foreRepo.count());
        summary.put("freeProjects", (long) projRepo.findFreeProjects().size());
        summary.put("attendancesToday", attRepo.countByAttendanceDate(LocalDate.now()));
        summary.put("clockedIn", attRepo.countByStatus(AttendanceStatus.CLOCKED_IN));
        summary.put("wagePayments", payRepo.count());

        return summary;
    }
}