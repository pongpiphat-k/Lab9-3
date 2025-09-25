package se331.lab9backend.rest.controller;

import org.springframework.web.bind.annotation.*;
import se331.lab9backend.rest.DTO.AuctionItemDto;
import se331.lab9backend.rest.DTO.Mappers;
import se331.lab9backend.rest.entity.AuctionItemType;
import se331.lab9backend.rest.service.AuctionItemService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/auction-items")
@CrossOrigin(origins = "http://localhost:5173")
public class AuctionItemController {
    private final AuctionItemService service;
    public AuctionItemController(AuctionItemService service){ this.service = service; }

    // GET /api/auction-items?description=...&type=BOOKS&maxSuccessfulBid=1000
    @GetMapping
    public List<AuctionItemDto> search(
            @RequestParam(required=false) String description,
            @RequestParam(required=false) AuctionItemType type,
            @RequestParam(required=false) BigDecimal maxSuccessfulBid
    ){
        return service.list(description, type, maxSuccessfulBid).stream().map(Mappers::toDto).toList();
    }
}
