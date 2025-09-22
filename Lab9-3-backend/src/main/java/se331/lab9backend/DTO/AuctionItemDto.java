package se331.lab9backend.DTO;

import se331.lab9backend.entity.AuctionItemType;

import java.math.BigDecimal;

public record AuctionItemDto(
        Long id,
        String description,
        AuctionItemType type,
        Integer bidsCount,
        BigDecimal successfulBidAmount
) {}