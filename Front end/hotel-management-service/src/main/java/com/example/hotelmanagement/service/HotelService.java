package com.example.hotelmanagement.service;

import com.example.hotelmanagement.model.Hotel;
import com.example.hotelmanagement.model.Services;
import com.example.hotelmanagement.repo.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Optional<Hotel> getHotelById(Long id) {
        return hotelRepository.findById(id);
    }

    public Hotel createHotel(Hotel hotel) {
        // Business rule: If servicesAvailable is false, clear service fields
        if (hotel.getServicesAvailable() == null || !hotel.getServicesAvailable()) {
            hotel.setFoodHowManyTimes(null);
            hotel.setFoodPrice(null);
            hotel.setLaundryPrice(null);
        }
        return hotelRepository.save(hotel);
    }

    public Optional<Hotel> updateHotel(Long id, Hotel updatedHotel) {
        return hotelRepository.findById(id)
                .map(existingHotel -> {
                    // Update basic fields
                    existingHotel.setName(updatedHotel.getName());
                    existingHotel.setAddress(updatedHotel.getAddress());
                    existingHotel.setCity(updatedHotel.getCity());
                    existingHotel.setState(updatedHotel.getState());
                    existingHotel.setPostalCode(updatedHotel.getPostalCode());
                    existingHotel.setPhoneNumber(updatedHotel.getPhoneNumber());
                    existingHotel.setEmail(updatedHotel.getEmail());
                    existingHotel.setDescription(updatedHotel.getDescription());
                    existingHotel.setCheckInTime(updatedHotel.getCheckInTime());
                    existingHotel.setCheckOutTime(updatedHotel.getCheckOutTime());
                    existingHotel.setEarlyCheckInTime(updatedHotel.getEarlyCheckInTime());
                    existingHotel.setEarlyCheckInAmount(updatedHotel.getEarlyCheckInAmount());
                    existingHotel.setLateCheckOutAmount(updatedHotel.getLateCheckOutAmount());
                    existingHotel.setLateCheckOutMaxHours(updatedHotel.getLateCheckOutMaxHours());
                    existingHotel.setDepositAmount(updatedHotel.getDepositAmount());
                    existingHotel.setServicesAvailable(updatedHotel.getServicesAvailable());
                    
                    // Business rule: If servicesAvailable is false, clear service fields
                    if (updatedHotel.getServicesAvailable() == null || !updatedHotel.getServicesAvailable()) {
                        existingHotel.setFoodHowManyTimes(null);
                        existingHotel.setFoodPrice(null);
                        existingHotel.setLaundryPrice(null);
                    } else {
                        existingHotel.setFoodHowManyTimes(updatedHotel.getFoodHowManyTimes());
                        existingHotel.setFoodPrice(updatedHotel.getFoodPrice());
                        existingHotel.setLaundryPrice(updatedHotel.getLaundryPrice());
                    }
                    
                    return hotelRepository.save(existingHotel);
                });
    }

    public boolean deleteHotel(Long id) {
        if (hotelRepository.existsById(id)) {
            hotelRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Hotel> changeStatus(Long id, String status) {
        return hotelRepository.findById(id)
                .map(hotel -> {
                    hotel.setStatus(status);
                    return hotelRepository.save(hotel);
                });
    }

    public List<Hotel> searchHotels(String name, String city, String state, String status, Boolean servicesAvailable) {
        return hotelRepository.searchHotels(name, city, state, status, servicesAvailable);
    }

    public List<Hotel> getHotelsByStatus(String status) {
        return hotelRepository.findByStatus(status);
    }

    public List<Hotel> getHotelsByCity(String city) {
        return hotelRepository.findByCity(city);
    }

    public List<Hotel> getHotelsWithServices() {
        return hotelRepository.findByServicesAvailableTrue();
    }

    public Optional<Hotel> getHotelServices(Long hotelId) {
        return hotelRepository.findById(hotelId);
    }

    public Optional<Hotel> updateHotelServices(Long hotelId, Integer foodHowManyTimes, Double foodPrice, Double laundryPrice) {
        return hotelRepository.findById(hotelId)
                .map(hotel -> {
                    if (hotel.getServicesAvailable() != null && hotel.getServicesAvailable()) {
                        hotel.setFoodHowManyTimes(foodHowManyTimes);
                        hotel.setFoodPrice(foodPrice);
                        hotel.setLaundryPrice(laundryPrice);
                        return hotelRepository.save(hotel);
                    }
                    throw new IllegalStateException("Hotel does not have services available");
                });
    }
}
