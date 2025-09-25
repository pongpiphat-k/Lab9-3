package se331.lab9backend.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.lab9backend.rest.entity.Bid;

public interface BidRepository extends JpaRepository<Bid, Long> {}

