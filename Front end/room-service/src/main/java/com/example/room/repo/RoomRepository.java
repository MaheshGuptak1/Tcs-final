package com.example.room.repo;

import com.example.room.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotelIdAndStatus(Long hotelId, String status);
    List<Room> findByHotelId(Long hotelId);
    List<Room> findByRoomTypeId(Long roomTypeId);
    long countByRoomTypeId(Long roomTypeId);
}

