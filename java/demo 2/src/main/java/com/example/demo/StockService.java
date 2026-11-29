package com.example.demo;

import com.aryan.grpc.Empty;
import com.aryan.grpc.StockRequest;
import com.aryan.grpc.StockResponse;
import com.aryan.grpc.StockTradingServiceGrpc;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockTradingServiceGrpc.StockTradingServiceBlockingStub stockStub;

    public StockDto getStockPrice(String symbol) {
        StockRequest request = StockRequest.newBuilder().setStockSymbol(symbol).build();
        return toDto(stockStub.getStockPrice(request));
    }

    public List<StockDto> getAllStockPrices() {
        return stockStub.getAllStockPrice(Empty.getDefaultInstance())
                .getStockResponseListList()
                .stream()
                .map(this::toDto)
                .toList();
    }

    private StockDto toDto(StockResponse r) {
        return new StockDto(r.getStockSymbol(), r.getPrice(), r.getTimestamp());
    }
}
