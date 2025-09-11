package com.example.roomtype;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class RoomTypeServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RoomTypeServiceApplication.class, args);
    }
}

