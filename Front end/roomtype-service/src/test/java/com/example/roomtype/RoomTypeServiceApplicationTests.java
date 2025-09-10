package com.example.roomtype;

import com.example.roomtype.model.RoomType;
import com.example.roomtype.repo.RoomTypeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RoomTypeServiceApplicationTests {

    @Autowired
    private RoomTypeRepository repository;

    @Test
    void shouldSaveAndFindRoomType() {
        RoomType roomType = new RoomType();
        roomType.setName("Deluxe Suite");
        roomType.setCapacity(4);
        roomType.setPrice(299.99);
        roomType.setPictureUrl("https://example.com/deluxe.jpg");

        RoomType saved = repository.save(roomType);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Deluxe Suite");
        assertThat(saved.getCapacity()).isEqualTo(4);
        assertThat(saved.getPrice()).isEqualTo(299.99);
    }

    @Test
    void shouldFindAllRoomTypes() {
        RoomType roomType1 = new RoomType();
        roomType1.setName("Standard");
        roomType1.setCapacity(2);
        roomType1.setPrice(99.99);

        RoomType roomType2 = new RoomType();
        roomType2.setName("Executive");
        roomType2.setCapacity(3);
        roomType2.setPrice(199.99);

        repository.save(roomType1);
        repository.save(roomType2);

        assertThat(repository.findAll()).hasSize(2);
    }
}