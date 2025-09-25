package se331.lab9backend.rest.DTO;


import se331.lab9backend.rest.entity.AuctionItem;

public class Mappers {
    public static AuctionItemDto toDto(AuctionItem a){
        return new AuctionItemDto(
                a.getId(), a.getDescription(), a.getType(),
                a.getBidsCount(), a.getSuccessfulBidAmount()
        );
    }
}
