package com.example.room;

import com.example.room.model.Room;
import com.example.room.repo.RoomRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RoomServiceApplicationTests {

    @Autowired
    private RoomRepository repository;

    @Test
    void shouldSaveAndFindRoom() {
        Room room = new Room();
        room.setRoomNumber("101");
        room.setHotelId(1L);
        room.setRoomTypeId(1L);
        room.setStatus("available");

        Room saved = repository.save(room);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getRoomNumber()).isEqualTo("101");
        assertThat(saved.getStatus()).isEqualTo("available");
    }

    @Test
    void shouldFindRoomsByHotelAndStatus() {
        Room room1 = new Room();
        room1.setRoomNumber("101");
        room1.setHotelId(1L);
        room1.setRoomTypeId(1L);
        room1.setStatus("available");

        Room room2 = new Room();
        room2.setRoomNumber("102");
        room2.setHotelId(1L);
        room2.setRoomTypeId(1L);
        room2.setStatus("occupied");

        Room room3 = new Room();
        room3.setRoomNumber("103");
        room3.setHotelId(2L);
        room3.setRoomTypeId(1L);
        room3.setStatus("available");

        repository.save(room1);
        repository.save(room2);
        repository.save(room3);

        List<Room> availableRooms = repository.findByHotelIdAndStatus(1L, "available");
        assertThat(availableRooms).hasSize(1);
        assertThat(availableRooms.get(0).getRoomNumber()).isEqualTo("101");
    }
}