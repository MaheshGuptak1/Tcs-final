package com.example.room.client;

import com.example.room.client.dto.HotelDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "hotel-service-client", url = "${services.gateway.base-url:http://localhost:8080}")
public interface HotelClient {
    @GetMapping("/api/hotels/{id}")
    HotelDto getHotel(@PathVariable("id") Long id);
}

