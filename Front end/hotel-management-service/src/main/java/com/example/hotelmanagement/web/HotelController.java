package com.example.hotelmanagement.web;

import com.example.hotelmanagement.model.Hotel;
import com.example.hotelmanagement.service.HotelService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin(origins = "*")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @Autowired
    private RoomServiceClient roomServiceClient;

    @Value("${services.gateway.base-url:http://localhost:8080}")
    private String gatewayBaseUrl;

    // GET /api/hotels - Get all hotels
    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {
        List<Hotel> hotels = hotelService.getAllHotels();
        return ResponseEntity.ok(hotels);
    }

    // GET /api/hotels/{id} - Get hotel by ID
    @GetMapping("/{id}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable Long id) {
        Optional<Hotel> hotel = hotelService.getHotelById(id);
        return hotel.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/hotels/{id}/rooms - Get rooms for a hotel via room-service
    @GetMapping("/{id}/rooms")
    public ResponseEntity<List<RoomDto>> getRoomsForHotel(@PathVariable Long id) {
        // Ensure hotel exists
        Optional<Hotel> hotel = hotelService.getHotelById(id);
        if (hotel.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<RoomDto> rooms = roomServiceClient.getRoomsByHotel(id);
        return ResponseEntity.ok(rooms);
    }

    // POST /api/hotels - Add new hotel
    @PostMapping
    public ResponseEntity<Hotel> createHotel(@Valid @RequestBody Hotel hotel) {
        Hotel createdHotel = hotelService.createHotel(hotel);
        return ResponseEntity.created(URI.create("/api/hotels/" + createdHotel.getId()))
                           .body(createdHotel);
    }

    // PUT /api/hotels/{id} - Update hotel
    @PutMapping("/{id}")
    public ResponseEntity<Hotel> updateHotel(@PathVariable Long id, @Valid @RequestBody Hotel hotel) {
        Optional<Hotel> updatedHotel = hotelService.updateHotel(id, hotel);
        return updatedHotel.map(ResponseEntity::ok)
                          .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/hotels/{id} - Delete hotel
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long id) {
        boolean deleted = hotelService.deleteHotel(id);
        return deleted ? ResponseEntity.noContent().build() 
                      : ResponseEntity.notFound().build();
    }

    // PUT /api/hotels/{id}/status - Change hotel status
    @PutMapping("/{id}/status")
    public ResponseEntity<Hotel> changeStatus(@PathVariable Long id, @RequestParam String status) {
        if (!status.equals("ACTIVE") && !status.equals("INACTIVE")) {
            return ResponseEntity.badRequest().build();
        }
        
        Optional<Hotel> updatedHotel = hotelService.changeStatus(id, status);
        return updatedHotel.map(ResponseEntity::ok)
                          .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/hotels/search - Search hotels by criteria
    @GetMapping("/search")
    public ResponseEntity<List<Hotel>> searchHotels(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Boolean servicesAvailable) {
        
        List<Hotel> hotels = hotelService.searchHotels(name, city, state, status, servicesAvailable);
        return ResponseEntity.ok(hotels);
    }

    // GET /api/hotels/status/{status} - Get hotels by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Hotel>> getHotelsByStatus(@PathVariable String status) {
        if (!status.equals("ACTIVE") && !status.equals("INACTIVE")) {
            return ResponseEntity.badRequest().build();
        }
        
        List<Hotel> hotels = hotelService.getHotelsByStatus(status);
        return ResponseEntity.ok(hotels);
    }

    // GET /api/hotels/city/{city} - Get hotels by city
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Hotel>> getHotelsByCity(@PathVariable String city) {
        List<Hotel> hotels = hotelService.getHotelsByCity(city);
        return ResponseEntity.ok(hotels);
    }

    // GET /api/hotels/services - Get hotels with services available
    @GetMapping("/services")
    public ResponseEntity<List<Hotel>> getHotelsWithServices() {
        List<Hotel> hotels = hotelService.getHotelsWithServices();
        return ResponseEntity.ok(hotels);
    }

    // GET /api/hotels/{id}/services - Get hotel services
    @GetMapping("/{id}/services")
    public ResponseEntity<Hotel> getHotelServices(@PathVariable Long id) {
        Optional<Hotel> hotel = hotelService.getHotelServices(id);
        return hotel.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/hotels/{id}/services - Update hotel services
    @PutMapping("/{id}/services")
    public ResponseEntity<Hotel> updateHotelServices(
            @PathVariable Long id, 
            @RequestParam Integer foodHowManyTimes,
            @RequestParam Double foodPrice,
            @RequestParam Double laundryPrice) {
        try {
            Optional<Hotel> updatedHotel = hotelService.updateHotelServices(id, foodHowManyTimes, foodPrice, laundryPrice);
            return updatedHotel.map(ResponseEntity::ok)
                              .orElse(ResponseEntity.notFound().build());
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
