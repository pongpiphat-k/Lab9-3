package se331.lab9backend.rest.controller;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import se331.lab9backend.rest.entity.AuctionItem;
import se331.lab9backend.rest.entity.AuctionItemType;
import se331.lab9backend.rest.entity.Bid;
import se331.lab9backend.rest.repository.AuctionItemRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(AuctionItemRepository repo) {
        return args -> {
            if (repo.count() > 0) return;

            AuctionItem a1 = item("Nintendo Switch OLED", AuctionItemType.ELECTRONICS,
                    List.of(bid(9500), bid(10200), bid(11000)));
            a1.setSuccessfulBid(a1.getBids().get(2)); // 11,000

            AuctionItem a2 = item("Oil Painting: Sunrise", AuctionItemType.ART,
                    List.of(bid(3000), bid(4200), bid(4800)));
            a2.setSuccessfulBid(a2.getBids().get(2)); // 4,800

            AuctionItem a3 = item("Classic Novel Set", AuctionItemType.BOOKS,
                    List.of(bid(800), bid(900), bid(1200))); // no winner yet

            AuctionItem a4 = item("Wooden Dining Chair", AuctionItemType.FURNITURE,
                    List.of(bid(1500), bid(1700), bid(1900)));
            a4.setSuccessfulBid(a4.getBids().get(2)); // 1,900

            AuctionItem a5 = item("Lego Space Shuttle", AuctionItemType.TOYS,
                    List.of(bid(1200), bid(1400), bid(1600))); // no winner

            repo.saveAll(List.of(a1, a2, a3, a4, a5));
        };
    }

    private static AuctionItem item(String desc, AuctionItemType type, List<Bid> bids) {
        AuctionItem a = new AuctionItem();
        a.setDescription(desc);
        a.setType(type);
        bids.forEach(a::addBid); // addBid sets bid.auctionItem(this)
        return a;
    }

    private static Bid bid(double amt) {
        Bid b = new Bid();
        b.setAmount(BigDecimal.valueOf(amt));
        b.setTime(LocalDateTime.now().minusMinutes((long) (Math.random() * 500)));
        return b;
    }
}
