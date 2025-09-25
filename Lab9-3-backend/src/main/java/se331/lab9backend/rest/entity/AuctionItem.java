package se331.lab9backend.rest.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuctionItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuctionItemType type;

    @OneToMany(mappedBy = "auctionItem", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("amount DESC, time ASC")
    private List<Bid> bids = new ArrayList<>();

    // 0..1 successfulBid that MUST belong to this item's bids
    @OneToOne
    @JoinColumn(name = "successful_bid_id", unique = true)
    private Bid successfulBid;

    /** helpers */
    public void addBid(Bid b) {
        if (b == null) return;
        b.setAuctionItem(this);
        bids.add(b);
    }

    @Transient
    public int getBidsCount() {
        return bids != null ? bids.size() : 0;
    }

    @Transient
    public BigDecimal getSuccessfulBidAmount() {
        return successfulBid != null ? successfulBid.getAmount() : null;
    }

    public void setSuccessfulBid(Bid b) {
        if (b != null && b.getAuctionItem() != this) addBid(b);
        this.successfulBid = b;
    }
}
