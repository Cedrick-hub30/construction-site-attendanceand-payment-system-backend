package kigali.construction.rw.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kigali.construction.rw.domain.WagePayment;
import kigali.construction.rw.service.WagePaymentService;

@RestController
@RequestMapping (value="/api/wage-payments")
public class WagePaymentController {

    @Autowired
    private WagePaymentService payServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveWagePayment(@RequestBody WagePayment wagePayment, @RequestParam UUID attendanceId){
        String returnedMessage = payServe.saveWagePayment(wagePayment, attendanceId);

        if(returnedMessage.equals("Wage payment saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else if(returnedMessage.equals("The attendance with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllWagePayments(){
        List<WagePayment> wagePayments = payServe.getAllWagePayments();
        return new ResponseEntity<>(wagePayments, HttpStatus.OK);
    }

    @GetMapping(value = "/worker/{idNumber}")
    public ResponseEntity<?> getPaymentsOfWorker(@PathVariable String idNumber){
        List<WagePayment> wagePayments = payServe.getPaymentsOfWorker(idNumber);
        return new ResponseEntity<>(wagePayments, HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteWagePayment(@PathVariable UUID id){
        String returnedMessage = payServe.deleteWagePayment(id);

        if(returnedMessage.equals("Wage payment deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }
}