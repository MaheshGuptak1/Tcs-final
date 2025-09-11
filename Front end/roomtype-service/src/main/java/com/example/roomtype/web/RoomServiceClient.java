package com.example.roomtype.web;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "room-service-client", url = "${services.gateway.base-url:http://localhost:8080}")
public interface RoomServiceClient {
    @GetMapping("/api/rooms/count/by-roomtype/{roomTypeId}")
    long countByRoomType(@PathVariable("roomTypeId") Long roomTypeId);
}

