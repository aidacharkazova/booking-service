package com.example.booking.controller;

import com.example.booking.client.FlightGrpcClient;
import com.example.flight.grpc.FlightResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final FlightGrpcClient flightGrpcClient;

    public BookingController(FlightGrpcClient flightGrpcClient) {
        this.flightGrpcClient = flightGrpcClient;
    }

    @GetMapping("/{flightId}")
    public FlightDto bookFlight(@PathVariable Long flightId) {
        FlightResponse response = flightGrpcClient.getFlight(flightId);
        return new FlightDto(
                response.getId(),
                response.getAirline(),
                response.getDeparture(),
                response.getDestination()
        );
    }

    public record FlightDto(long id, String airline, String departure, String destination) {}
}
