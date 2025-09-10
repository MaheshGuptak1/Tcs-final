package com.example.hotelmanagement;

import com.example.hotelmanagement.model.Hotel;
import com.example.hotelmanagement.repo.HotelRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class HotelManagementServiceApplicationTests {

    @Autowired
    private HotelRepository repository;

    @Test
    void shouldSaveAndFindHotel() {
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setAddress("123 Test St");
        hotel.setCity("Test City");
        hotel.setState("Test State");
        hotel.setPostalCode("12345");
        hotel.setPhoneNumber("123-456-7890");
        hotel.setEmail("test@hotel.com");
        hotel.setDescription("A test hotel");
        hotel.setCheckInTime("2:00 PM");
        hotel.setCheckOutTime("11:00 AM");
        hotel.setEarlyCheckInTime("9:00 AM");
        hotel.setEarlyCheckInAmount(700.0);
        hotel.setLateCheckOutAmount(300.0);
        hotel.setLateCheckOutMaxHours(2);
        hotel.setDepositAmount(600.0);
        hotel.setServicesAvailable(true);
        hotel.setStatus("ACTIVE");

        Hotel saved = repository.save(hotel);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Test Hotel");
        assertThat(saved.getServicesAvailable()).isTrue();
    }

    @Test
    void shouldFindHotelsByStatus() {
        Hotel hotel1 = new Hotel();
        hotel1.setName("Active Hotel");
        hotel1.setStatus("ACTIVE");
        hotel1.setCity("City1");
        hotel1.setAddress("Address1");
        hotel1.setPhoneNumber("123-456-7890");
        hotel1.setEmail("test1@hotel.com");
        hotel1.setCheckInTime("2:00 PM");
        hotel1.setCheckOutTime("11:00 AM");
        hotel1.setEarlyCheckInTime("9:00 AM");
        hotel1.setEarlyCheckInAmount(700.0);
        hotel1.setLateCheckOutAmount(300.0);
        hotel1.setLateCheckOutMaxHours(2);
        hotel1.setDepositAmount(600.0);
        hotel1.setServicesAvailable(false);

        Hotel hotel2 = new Hotel();
        hotel2.setName("Inactive Hotel");
        hotel2.setStatus("INACTIVE");
        hotel2.setCity("City2");
        hotel2.setAddress("Address2");
        hotel2.setPhoneNumber("123-456-7891");
        hotel2.setEmail("test2@hotel.com");
        hotel2.setCheckInTime("2:00 PM");
        hotel2.setCheckOutTime("11:00 AM");
        hotel2.setEarlyCheckInTime("9:00 AM");
        hotel2.setEarlyCheckInAmount(700.0);
        hotel2.setLateCheckOutAmount(300.0);
        hotel2.setLateCheckOutMaxHours(2);
        hotel2.setDepositAmount(600.0);
        hotel2.setServicesAvailable(false);

        repository.save(hotel1);
        repository.save(hotel2);

        assertThat(repository.findByStatus("ACTIVE")).hasSize(1);
        assertThat(repository.findByStatus("INACTIVE")).hasSize(1);
    }
}
