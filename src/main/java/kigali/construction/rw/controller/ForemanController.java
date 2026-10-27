package kigali.construction.rw.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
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

import kigali.construction.rw.domain.Foreman;
import kigali.construction.rw.service.ForemanService;

@RestController
@RequestMapping (value="/api/foremen")
public class ForemanController {

    @Autowired
    private ForemanService foreServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveForeman(@RequestBody Foreman foreman, @RequestParam(required = false) UUID projectId){
        String returnedMessage = foreServe.saveForeman(foreman, projectId);

        if(returnedMessage.equals("Foreman saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else if(returnedMessage.equals("The project with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllForemen(){
        List<Foreman> foremen = foreServe.getAllForemen();
        return new ResponseEntity<>(foremen, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getForemanById(@PathVariable UUID id){
        Optional<Foreman> foreman = foreServe.getForemanById(id);

        if(foreman.isPresent()){
            return new ResponseEntity<>(foreman.get(), HttpStatus.OK);
        }else{
            return new ResponseEntity<>("The foreman with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateForeman(@PathVariable UUID id, @RequestBody Foreman foreman){
        String returnedMessage = foreServe.updateForeman(id, foreman);

        if(returnedMessage.equals("Foreman updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteForeman(@PathVariable UUID id){
        String returnedMessage = foreServe.deleteForeman(id);

        if(returnedMessage.equals("Foreman deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The foreman with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @PutMapping(value = "/{foremanId}/trades/{tradeId}")
    public ResponseEntity<?> addTradeToForeman(@PathVariable UUID foremanId, @PathVariable UUID tradeId){
        String returnedMessage = foreServe.addTradeToForeman(foremanId, tradeId);

        if(returnedMessage.equals("Trade added to the foreman")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The foreman with that id does not exist") || returnedMessage.equals("That trade does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/by-trade")
    public ResponseEntity<?> getForemenByTrade(@RequestParam String name){
        List<Foreman> foremen = foreServe.getForemenByTrade(name);
        return new ResponseEntity<>(foremen, HttpStatus.OK);
    }

    @PatchMapping(value = "/{foremanId}/project")
    public ResponseEntity<?> changeProject(@PathVariable UUID foremanId, @RequestParam int projectNumber){
        String returnedMessage = foreServe.changeProject(foremanId, projectNumber);

        if(returnedMessage.equals("Project changed successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The foreman with that id does not exist") || returnedMessage.equals("The project with that projectNumber does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }
}