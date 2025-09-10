package com.example.room.web;

import com.example.room.model.Room;
import com.example.room.repo.RoomRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomRepository repository;

    public RoomController(RoomRepository repository) {
        this.repository = repository;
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

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

