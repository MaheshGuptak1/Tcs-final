package com.example.room.client;

import com.example.room.client.dto.RoomTypeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "roomtype-service-client", url = "${services.gateway.base-url:http://localhost:8080}")
public interface RoomTypeClient {
    @GetMapping("/api/room-types/{id}")
    RoomTypeDto getRoomType(@PathVariable("id") Long id);
}

