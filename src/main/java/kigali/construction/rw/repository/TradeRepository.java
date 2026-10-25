package kigali.construction.rw.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Trade;

@Repository
public interface TradeRepository extends JpaRepository<Trade,UUID> {

    Optional<Trade> findByNameIgnoreCase(String name);

    @Query("SELECT t FROM Trade t WHERE t.foremen IS EMPTY")
    List<Trade> findUnusedTrades();
}