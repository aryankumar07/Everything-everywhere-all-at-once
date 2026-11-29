package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping
    public List<StockDto> getAll() {
        return stockService.getAllStockPrices();
    }

    @GetMapping("/{symbol}")
    public StockDto getOne(@PathVariable String symbol) {
        return stockService.getStockPrice(symbol);
    }
}
