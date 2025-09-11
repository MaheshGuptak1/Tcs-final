package com.example.hotelmanagement.web;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "room-service-client", url = "${services.gateway.base-url:http://localhost:8080}")
public interface RoomServiceClient {
    @GetMapping("/api/rooms/by-hotel/{hotelId}")
    List<RoomDto> getRoomsByHotel(@PathVariable("hotelId") Long hotelId);
}

