package se331.lab9backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.*;
import java.math.BigDecimal;

@Entity
@NoArgsConstructor
@AllArgsConstructor
public class AuctionItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) private String description;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private AuctionItemType type;

    @OneToMany(mappedBy = "auctionItem", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("amount DESC, time ASC")
    private List<Bid> bids = new ArrayList<>();

    // 0..1 successfulBid that MUST belong to this item's bids
    @OneToOne
    @JoinColumn(name = "successful_bid_id", unique = true)
    private Bid successfulBid;

    // helpers
    public void addBid(Bid b){ b.setAuctionItem(this); bids.add(b); }
    public int getBidsCount(){ return bids.size(); }
    public BigDecimal getSuccessfulBidAmount(){ return successfulBid != null ? successfulBid.getAmount() : null; }

    public Long getId() {
    }

    public String getDescription() {
    }

    public AuctionItemType getType() {
    }

    public void setDescription(String desc) {
    }

    public List<Object> getBids() {
    }

    public void setType(AuctionItemType type) {
    }

    // getters/setters (or Lombok @Data)
    /* ...getters/setters/constructors... */
}
