package com.example.hotelmanagement.repo;

import com.example.hotelmanagement.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    
    // Find hotels by status
    List<Hotel> findByStatus(String status);
    
    // Find hotels by city
    List<Hotel> findByCity(String city);
    
    // Find hotels by city and status
    List<Hotel> findByCityAndStatus(String city, String status);
    
    // Search hotels by name (case insensitive)
    List<Hotel> findByNameContainingIgnoreCase(String name);
    
    // Find hotels with services available
    List<Hotel> findByServicesAvailableTrue();
    
    // Custom query for complex search
    @Query("SELECT h FROM Hotel h WHERE " +
           "(:name IS NULL OR LOWER(h.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:city IS NULL OR LOWER(h.city) LIKE LOWER(CONCAT('%', :city, '%'))) AND " +
           "(:state IS NULL OR LOWER(h.state) LIKE LOWER(CONCAT('%', :state, '%'))) AND " +
           "(:status IS NULL OR h.status = :status) AND " +
           "(:servicesAvailable IS NULL OR h.servicesAvailable = :servicesAvailable)")
    List<Hotel> searchHotels(@Param("name") String name, 
                            @Param("city") String city, 
                            @Param("state") String state, 
                            @Param("status") String status, 
                            @Param("servicesAvailable") Boolean servicesAvailable);
}
