package se331.lab9backend.rest.repository;


import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import se331.lab9backend.rest.entity.AuctionItem;
import se331.lab9backend.rest.entity.AuctionItemType;

import java.math.BigDecimal;
import java.util.List;

public interface AuctionItemRepository extends JpaRepository<AuctionItem, Long> {

    // 3.2 by description (case-insensitive contains)
    List<AuctionItem> findByDescriptionContainingIgnoreCase(String description);

    // 3.5 description + type (both filters optional will be done in service)
    List<AuctionItem> findByDescriptionContainingIgnoreCaseAndType(String description, AuctionItemType type);

    // 3.3 successfulBid amount < value
    @Query("""
         select a from AuctionItem a
         where a.successfulBid is not null
           and a.successfulBid.amount < :max
         """)
    List<AuctionItem> findBySuccessfulBidAmountLessThan(@Param("max") BigDecimal max);
}
