package kigali.construction.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kigali.construction.rw.domain.Foreman;
import kigali.construction.rw.domain.Project;
import kigali.construction.rw.domain.Trade;
import kigali.construction.rw.repository.AttendanceRepository;
import kigali.construction.rw.repository.ForemanRepository;
import kigali.construction.rw.repository.ProjectRepository;
import kigali.construction.rw.repository.TradeRepository;

@Service
public class ForemanService {

    @Autowired
    private ForemanRepository foreRepo;

    @Autowired
    private ProjectRepository projRepo;

    @Autowired
    private TradeRepository tradeRepo;

    @Autowired
    private AttendanceRepository attRepo;

    public String saveForeman(Foreman foreman, UUID projectId){
        if(projectId != null){
            Optional<Project> project = projRepo.findById(projectId);

            if(project.isEmpty()){
                return "The project with that id does not exist";
            }

            if(foreRepo.existsByProject(project.get())){
                return "That project is taken by another foreman";
            }

            foreman.setProject(project.get());
        }

        foreRepo.save(foreman);
        return "Foreman saved successfully";
    }

    public List<Foreman> getAllForemen(){
        return foreRepo.findAll();
    }

    public Optional<Foreman> getForemanById(UUID id){
        return foreRepo.findById(id);
    }

    public String updateForeman(UUID id, Foreman foreman){
        Optional<Foreman> existingForeman = foreRepo.findById(id);

        if(existingForeman.isEmpty()){
            return "The foreman with that id does not exist";
        }

        Foreman foremanToUpdate = existingForeman.get();
        foremanToUpdate.setFirstName(foreman.getFirstName());
        foremanToUpdate.setLastName(foreman.getLastName());
        foremanToUpdate.setPhone(foreman.getPhone());

        foreRepo.save(foremanToUpdate);
        return "Foreman updated successfully";
    }

    public String deleteForeman(UUID id){
        if(!foreRepo.existsById(id)){
            return "The foreman with that id does not exist";
        }

        if(attRepo.existsByForeman_Id(id)){
            return "That foreman has attendances and cannot be deleted";
        }

        foreRepo.deleteById(id);
        return "Foreman deleted successfully";
    }

    @Transactional
    public String addTradeToForeman(UUID foremanId, UUID tradeId){
        Optional<Foreman> foreman = foreRepo.findById(foremanId);

        if(foreman.isEmpty()){
            return "The foreman with that id does not exist";
        }

        Optional<Trade> trade = tradeRepo.findById(tradeId);

        if(trade.isEmpty()){
            return "That trade does not exist";
        }

        if(foreman.get().getTrades().contains(trade.get())){
            return "The foreman already has that trade";
        }

        foreman.get().getTrades().add(trade.get());
        foreRepo.save(foreman.get());
        return "Trade added to the foreman";
    }

    public List<Foreman> getForemenByTrade(String name){
        return foreRepo.findForemenByTrade(name);
    }

    @Transactional
    public String changeProject(UUID foremanId, int projectNumber){
        Optional<Foreman> foreman = foreRepo.findById(foremanId);

        if(foreman.isEmpty()){
            return "The foreman with that id does not exist";
        }

        Optional<Project> project = projRepo.findByProjectNumber(projectNumber);

        if(project.isEmpty()){
            return "The project with that projectNumber does not exist";
        }

        if(foreRepo.existsByProject(project.get())){
            return "That project is taken by another foreman";
        }

        foreman.get().setProject(project.get());
        foreRepo.save(foreman.get());
        return "Project changed successfully";
    }
}