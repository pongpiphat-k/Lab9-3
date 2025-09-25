package se331.lab9backend.rest.service;
import org.springframework.stereotype.Service;
import se331.lab9backend.rest.entity.AuctionItem;
import se331.lab9backend.rest.entity.AuctionItemType;
import se331.lab9backend.rest.repository.AuctionItemRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AuctionItemService {
    private final AuctionItemRepository repo;
    public AuctionItemService(AuctionItemRepository repo){ this.repo = repo; }

    public List<AuctionItem> list(String description, AuctionItemType type, BigDecimal maxSuccessful){
        if (maxSuccessful != null) return repo.findBySuccessfulBidAmountLessThan(maxSuccessful);
        if (description != null && type != null) return repo.findByDescriptionContainingIgnoreCaseAndType(description, type);
        if (description != null) return repo.findByDescriptionContainingIgnoreCase(description);
        return repo.findAll();
    }
}
