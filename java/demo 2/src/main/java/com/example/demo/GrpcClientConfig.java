package com.example.demo;

import com.aryan.grpc.StockTradingServiceGrpc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.client.GrpcChannelFactory;

@Configuration
public class GrpcClientConfig {

    @Bean
    StockTradingServiceGrpc.StockTradingServiceBlockingStub stockStub(GrpcChannelFactory channels) {
        return StockTradingServiceGrpc.newBlockingStub(channels.createChannel("stock"));
    }
}
