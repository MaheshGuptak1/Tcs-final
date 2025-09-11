package com.example.room.web;

import com.example.room.model.Room;
import com.example.room.repo.RoomRepository;
import org.springframework.beans.factory.annotation.Value;
import com.example.room.client.HotelClient;
import com.example.room.client.RoomTypeClient;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomRepository repository;
    private final HotelClient hotelClient;
    private final RoomTypeClient roomTypeClient;
    @Value("${services.validate.enabled:false}")
    private boolean validationEnabled;

    public RoomController(RoomRepository repository, HotelClient hotelClient, RoomTypeClient roomTypeClient) {
        this.repository = repository;
        this.hotelClient = hotelClient;
        this.roomTypeClient = roomTypeClient;
    }

    @GetMapping
    public List<Room> all() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Room> byId(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Room> create(@Valid @RequestBody Room room) {
        if (room.getStatus() == null || room.getStatus().isBlank()) {
            room.setStatus("available");
        }
        if (validationEnabled) {
            try {
                hotelClient.getHotel(room.getHotelId());
                roomTypeClient.getRoomType(room.getRoomTypeId());
            } catch (Exception e) {
                return ResponseEntity.badRequest().build();
            }
        }
        Room saved = repository.save(room);
        return ResponseEntity.created(URI.create("/api/rooms/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> update(@PathVariable Long id, @Valid @RequestBody Room updated) {
        return repository.findById(id).map(existing -> {
            existing.setRoomNumber(updated.getRoomNumber());
            existing.setHotelId(updated.getHotelId());
            existing.setRoomTypeId(updated.getRoomTypeId());
            existing.setStatus(updated.getStatus());
            if (validationEnabled) {
                try {
                    hotelClient.getHotel(existing.getHotelId());
                    roomTypeClient.getRoomType(existing.getRoomTypeId());
                } catch (Exception e) {
                    return ResponseEntity.badRequest().build();
                }
            }
            return ResponseEntity.ok(repository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Room> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return repository.findById(id).map(room -> {
            // Simple lifecycle control
            room.setStatus(status);
            return ResponseEntity.ok(repository.save(room));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/available")
    public List<Room> available(@RequestParam Long hotelId) {
        return repository.findByHotelIdAndStatus(hotelId, "available");
    }

    @GetMapping("/by-hotel/{hotelId}")
    public List<Room> byHotel(@PathVariable Long hotelId) {
        return repository.findByHotelId(hotelId);
    }

    @GetMapping("/by-roomtype/{roomTypeId}")
    public List<Room> byRoomType(@PathVariable Long roomTypeId) {
        return repository.findByRoomTypeId(roomTypeId);
    }

    @GetMapping("/count/by-roomtype/{roomTypeId}")
    public long countByRoomType(@PathVariable Long roomTypeId) {
        return repository.countByRoomTypeId(roomTypeId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

