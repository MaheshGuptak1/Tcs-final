package com.example.roomtype.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI roomTypeServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Room Type Service API")
                        .description("API for managing room types in the Hotel Management System")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Hotel Management Team")
                                .email("hotel@example.com")));
    }
}