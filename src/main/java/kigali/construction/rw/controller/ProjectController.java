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
import org.springframework.web.bind.annotation.RestController;

import kigali.construction.rw.domain.Project;
import kigali.construction.rw.service.ProjectService;

@RestController
@RequestMapping (value="/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveProject(@RequestBody Project project){
        String returnedMessage = projServe.saveProject(project);

        if(returnedMessage.equals("Project saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllProjects(){
        List<Project> projects = projServe.getAllProjects();
        return new ResponseEntity<>(projects, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getProjectById(@PathVariable UUID id){
        Optional<Project> project = projServe.getProjectById(id);

        if(project.isPresent()){
            return new ResponseEntity<>(project.get(), HttpStatus.OK);
        }else{
            return new ResponseEntity<>("The project with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateProject(@PathVariable UUID id, @RequestBody Project project){
        String returnedMessage = projServe.updateProject(id, project);

        if(returnedMessage.equals("Project updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The project with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable UUID id){
        String returnedMessage = projServe.deleteProject(id);

        if(returnedMessage.equals("Project deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The project with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/free")
    public ResponseEntity<?> getFreeProjects(){
        List<Project> projects = projServe.getFreeProjects();
        return new ResponseEntity<>(projects, HttpStatus.OK);
    }
}