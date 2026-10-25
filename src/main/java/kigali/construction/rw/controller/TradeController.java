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

import kigali.construction.rw.domain.Trade;
import kigali.construction.rw.service.TradeService;

@RestController
@RequestMapping (value="/api/trades")
public class TradeController {

    @Autowired
    private TradeService tradeServe;

    @PostMapping(value = "/save")
    public ResponseEntity<?> saveTrade(@RequestBody Trade trade){
        String returnedMessage = tradeServe.saveTrade(trade);

        if(returnedMessage.equals("Trade saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<?> getAllTrades(){
        List<Trade> trades = tradeServe.getAllTrades();
        return new ResponseEntity<>(trades, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getTradeById(@PathVariable UUID id){
        Optional<Trade> trade = tradeServe.getTradeById(id);

        if(trade.isPresent()){
            return new ResponseEntity<>(trade.get(), HttpStatus.OK);
        }else{
            return new ResponseEntity<>("The trade with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateTrade(@PathVariable UUID id, @RequestBody Trade trade){
        String returnedMessage = tradeServe.updateTrade(id, trade);

        if(returnedMessage.equals("Trade updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The trade with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteTrade(@PathVariable UUID id){
        String returnedMessage = tradeServe.deleteTrade(id);

        if(returnedMessage.equals("Trade deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else if(returnedMessage.equals("The trade with that id does not exist")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/unused")
    public ResponseEntity<?> getUnusedTrades(){
        List<Trade> trades = tradeServe.getUnusedTrades();
        return new ResponseEntity<>(trades, HttpStatus.OK);
    }
}