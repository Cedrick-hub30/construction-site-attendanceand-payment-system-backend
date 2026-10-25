package kigali.construction.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.construction.rw.domain.Project;
import kigali.construction.rw.repository.ForemanRepository;
import kigali.construction.rw.repository.ProjectRepository;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projRepo;

    @Autowired
    private ForemanRepository foreRepo;

    public String saveProject(Project project){
        if(projRepo.findByProjectNumber(project.getProjectNumber()).isPresent()){
            return "A project with that projectNumber already exists";
        }

        projRepo.save(project);
        return "Project saved successfully";
    }

    public List<Project> getAllProjects(){
        return projRepo.findAll();
    }

    public Optional<Project> getProjectById(UUID id){
        return projRepo.findById(id);
    }

    public String updateProject(UUID id, Project project){
        Optional<Project> existingProject = projRepo.findById(id);

        if(existingProject.isEmpty()){
            return "The project with that id does not exist";
        }

        Optional<Project> sameNumber = projRepo.findByProjectNumber(project.getProjectNumber());

        if(sameNumber.isPresent() && !sameNumber.get().getId().equals(id)){
            return "A project with that projectNumber already exists";
        }

        Project projectToUpdate = existingProject.get();
        projectToUpdate.setProjectNumber(project.getProjectNumber());
        projectToUpdate.setName(project.getName());

        projRepo.save(projectToUpdate);
        return "Project updated successfully";
    }

    public String deleteProject(UUID id){
        Optional<Project> existingProject = projRepo.findById(id);

        if(existingProject.isEmpty()){
            return "The project with that id does not exist";
        }

        if(foreRepo.existsByProject(existingProject.get())){
            return "That project has a foreman and cannot be deleted";
        }

        projRepo.deleteById(id);
        return "Project deleted successfully";
    }

    public List<Project> getFreeProjects(){
        return projRepo.findFreeProjects();
    }
}