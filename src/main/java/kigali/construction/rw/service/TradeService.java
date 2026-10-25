package kigali.construction.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.construction.rw.domain.Trade;
import kigali.construction.rw.repository.ForemanRepository;
import kigali.construction.rw.repository.TradeRepository;

@Service
public class TradeService {

    @Autowired
    private TradeRepository tradeRepo;

    @Autowired
    private ForemanRepository foreRepo;

    public String saveTrade(Trade trade){
        if(tradeRepo.findByNameIgnoreCase(trade.getName()).isPresent()){
            return "A trade with that name already exists";
        }

        tradeRepo.save(trade);
        return "Trade saved successfully";
    }

    public List<Trade> getAllTrades(){
        return tradeRepo.findAll();
    }

    public Optional<Trade> getTradeById(UUID id){
        return tradeRepo.findById(id);
    }

    public String updateTrade(UUID id, Trade trade){
        Optional<Trade> existingTrade = tradeRepo.findById(id);

        if(existingTrade.isEmpty()){
            return "The trade with that id does not exist";
        }

        Optional<Trade> sameName = tradeRepo.findByNameIgnoreCase(trade.getName());

        if(sameName.isPresent() && !sameName.get().getId().equals(id)){
            return "A trade with that name already exists";
        }

        Trade tradeToUpdate = existingTrade.get();
        tradeToUpdate.setName(trade.getName());

        tradeRepo.save(tradeToUpdate);
        return "Trade updated successfully";
    }

    public String deleteTrade(UUID id){
        if(!tradeRepo.existsById(id)){
            return "The trade with that id does not exist";
        }

        if(foreRepo.existsByTrades_Id(id)){
            return "That trade is held by a foreman and cannot be deleted";
        }

        tradeRepo.deleteById(id);
        return "Trade deleted successfully";
    }

    public List<Trade> getUnusedTrades(){
        return tradeRepo.findUnusedTrades();
    }
}