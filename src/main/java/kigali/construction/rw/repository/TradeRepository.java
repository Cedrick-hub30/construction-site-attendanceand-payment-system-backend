package kigali.construction.rw.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kigali.construction.rw.domain.Trade;

@Repository
public interface TradeRepository extends JpaRepository<Trade,UUID> {

    Optional<Trade> findByNameIgnoreCase(String name);
}