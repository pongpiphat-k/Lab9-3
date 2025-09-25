package se331.lab9backend.rest.entity;

import jakarta.persistence.*;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Bid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Setter
    @Column(nullable = false)
    private LocalDateTime time;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "auction_item_id", nullable = false)
    private AuctionItem auctionItem;

    public Bid() { }

    public Bid(BigDecimal amount, LocalDateTime time) {
        this.amount = amount;
        this.time = time;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public AuctionItem getAuctionItem() {
        return auctionItem;
    }

    @PrePersist
    protected void onCreate() {
        if (this.time == null) {
            this.time = LocalDateTime.now();
        }
    }
}
