package kigali.construction.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.construction.rw.domain.Worker;
import kigali.construction.rw.repository.AttendanceRepository;
import kigali.construction.rw.repository.ForemanRepository;
import kigali.construction.rw.repository.WorkerRepository;

@Service
public class WorkerService {

    @Autowired
    private WorkerRepository workRepo;

    @Autowired
    private AttendanceRepository attRepo;

    @Autowired
    private ForemanRepository foreRepo;

    public String saveWorker(Worker worker){
        if(workRepo.findByIdNumber(worker.getIdNumber()).isPresent()){
            return "A worker with that idNumber already exists";
        }

        workRepo.save(worker);
        return "Worker saved successfully";
    }

    public List<Worker> getAllWorkers(){
        return workRepo.findAll();
    }

    public Optional<Worker> getWorkerById(UUID id){
        return workRepo.findById(id);
    }

    public String updateWorker(UUID id, Worker worker){
        Optional<Worker> existingWorker = workRepo.findById(id);

        if(existingWorker.isEmpty()){
            return "The worker with that id does not exist";
        }

        Optional<Worker> sameIdNumber = workRepo.findByIdNumber(worker.getIdNumber());

        if(sameIdNumber.isPresent() && !sameIdNumber.get().getId().equals(id)){
            return "A worker with that idNumber already exists";
        }

        Worker workerToUpdate = existingWorker.get();
        workerToUpdate.setFirstName(worker.getFirstName());
        workerToUpdate.setLastName(worker.getLastName());
        workerToUpdate.setIdNumber(worker.getIdNumber());
        workerToUpdate.setPhone(worker.getPhone());

        workRepo.save(workerToUpdate);
        return "Worker updated successfully";
    }

    public String deleteWorker(UUID id){
        if(!workRepo.existsById(id)){
            return "The worker with that id does not exist";
        }

        if(attRepo.existsByWorker_Id(id)){
            return "That worker has attendances and cannot be deleted";
        }

        workRepo.deleteById(id);
        return "Worker deleted successfully";
    }

    public List<Worker> getWorkersByLastName(String lastName){
        return workRepo.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }

    public Optional<List<Worker>> getWorkersOfForeman(UUID foremanId){
        if(!foreRepo.existsById(foremanId)){
            return Optional.empty();
        }

        return Optional.of(workRepo.findWorkersOfForeman(foremanId));
    }
}