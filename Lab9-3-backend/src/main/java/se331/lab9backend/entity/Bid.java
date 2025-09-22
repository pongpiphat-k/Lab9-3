package se331.lab9backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Bid {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDateTime time;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private AuctionItem auctionItem;

    public void setAuctionItem(AuctionItem auctionItem) {
    }

    public void setAmount(BigDecimal bigDecimal) {
    }

    public void setTime(LocalDateTime localDateTime) {
    }

    // getters/setters/constructors
    /* ... */
}
