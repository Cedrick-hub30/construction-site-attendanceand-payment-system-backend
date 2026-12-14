package kigali.construction.rw.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kigali.construction.rw.domain.Worker;
import kigali.construction.rw.service.WorkerService;

@RestController
@RequestMapping(value = "/api/workers")
public class WorkerController {

    @Autowired
    private WorkerService workServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveWorker(@RequestBody Worker worker) {
        String returnedMessage = workServe.saveWorker(worker);

        if (returnedMessage.equals("Worker saved successfully")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllWorkers() {
        List<Worker> workers = workServe.getAllWorkers();
        return new ResponseEntity<>(workers, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getWorkerById(@PathVariable UUID id) {
        Optional<Worker> worker = workServe.getWorkerById(id);

        if (worker.isPresent()) {
            return new ResponseEntity<>(worker.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The worker with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateWorker(@PathVariable UUID id, @RequestBody Worker worker) {
        String returnedMessage = workServe.updateWorker(id, worker);

        if (returnedMessage.equals("Worker updated successfully")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        } else if (returnedMessage.equals("The worker with that id does not exist")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteWorker(@PathVariable UUID id) {
        String returnedMessage = workServe.deleteWorker(id);

        if (returnedMessage.equals("Worker deleted successfully")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        } else if (returnedMessage.equals("The worker with that id does not exist")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/by-last-name")
    public ResponseEntity<?> getWorkersByLastName(@RequestParam String lastName) {
        List<Worker> workers = workServe.getWorkersByLastName(lastName);
        return new ResponseEntity<>(workers, HttpStatus.OK);
    }

    @GetMapping(value = "/of-foreman/{foremanId}")
    public ResponseEntity<?> getWorkersOfForeman(@PathVariable UUID foremanId) {
        Optional<List<Worker>> workers = workServe.getWorkersOfForeman(foremanId);

        if (workers.isPresent()) {
            return new ResponseEntity<>(workers.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The foreman with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }
}