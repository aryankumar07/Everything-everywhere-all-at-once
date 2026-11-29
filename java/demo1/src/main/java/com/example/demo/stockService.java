package com.example.demo;

import com.aryan.grpc.*;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;
import java.util.concurrent.TimeUnit;

@GrpcService
@RequiredArgsConstructor
public class stockService extends StockTradingServiceGrpc.StockTradingServiceImplBase {

    private final StockRepository stockRepository;

    @Override
    public void getStockPrice(StockRequest request, StreamObserver<StockResponse> responseObserver) {
        String symbol = request.getStockSymbol();

        Stock stock = stockRepository.findFirstByStockSymbolOrderByTimestampDesc(symbol);

        StockResponse response = StockResponse.newBuilder()
                .setStockSymbol(stock.getStockSymbol())
                .setPrice(stock.getPrice())
                .setTimestamp(stock.getTimestamp().toString())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();

    }

    @Override
    public void getAllStockPrice(Empty request, StreamObserver<StockRespnseList> responseObserver) {

        List<Stock> stockList = stockRepository.findAll();

        List<StockResponse> list = stockList.stream().map(stock -> {
           return StockResponse.newBuilder()
                   .setStockSymbol(stock.getStockSymbol())
                   .setPrice(stock.getPrice())
                   .setTimestamp(stock.getTimestamp().toString())
                   .build();

        }).toList();

        StockRespnseList stockRespnseList = StockRespnseList.newBuilder().addAllStockResponseList(list).build();

        responseObserver.onNext(stockRespnseList);
        responseObserver.onCompleted();
    }

    @Override
    public void getStockPriceList(StockRequest request, StreamObserver<StockResponse> responseObserver) {

        List<Stock> stocks = stockRepository.findAllByStockSymbol(request.getStockSymbol());

        try {
            for (Stock st : stocks) {
                StockResponse stockResponse = StockResponse.newBuilder()
                        .setStockSymbol(st.getStockSymbol())
                        .setPrice(st.getPrice())
                        .setTimestamp(st.getTimestamp().toString())
                        .build();
                responseObserver.onNext(stockResponse);
                TimeUnit.SECONDS.sleep(1);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        responseObserver.onCompleted();

    }
}
