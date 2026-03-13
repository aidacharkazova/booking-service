package com.example.booking.client;

import com.example.flight.grpc.FlightRequest;
import com.example.flight.grpc.FlightResponse;
import com.example.flight.grpc.FlightServiceGrpc;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class FlightGrpcClient {

    @GrpcClient("flight-service")
    private FlightServiceGrpc.FlightServiceBlockingStub flightStub;

    public FlightResponse getFlight(Long id) {
        FlightRequest request = FlightRequest.newBuilder()
                .setId(id)
                .build();

        return flightStub.getFlightById(request);
    }
}
