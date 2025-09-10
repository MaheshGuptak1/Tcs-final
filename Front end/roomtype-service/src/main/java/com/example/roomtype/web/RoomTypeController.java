package com.example.roomtype.web;

import com.example.roomtype.model.RoomType;
import com.example.roomtype.repo.RoomTypeRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/room-types")
public class RoomTypeController {
    private final RoomTypeRepository repository;

    public RoomTypeController(RoomTypeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<RoomType> all() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<RoomType> byId(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RoomType> create(@Valid @RequestBody RoomType roomType) {
        RoomType saved = repository.save(roomType);
        return ResponseEntity.created(URI.create("/api/room-types/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomType> update(@PathVariable Long id, @Valid @RequestBody RoomType updated) {
        return repository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setCapacity(updated.getCapacity());
            existing.setPrice(updated.getPrice());
            existing.setPictureUrl(updated.getPictureUrl());
            return ResponseEntity.ok(repository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

