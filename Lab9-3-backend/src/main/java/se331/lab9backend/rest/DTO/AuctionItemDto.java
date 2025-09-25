package se331.lab9backend.rest.DTO;

import se331.lab9backend.rest.entity.AuctionItemType;

import java.math.BigDecimal;

public record AuctionItemDto(
        Long id,
        String description,
        AuctionItemType type,
        Integer bidsCount,
        BigDecimal successfulBidAmount
) {}