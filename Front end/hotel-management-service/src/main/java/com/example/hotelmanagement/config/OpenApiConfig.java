package com.example.hotelmanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI hotelManagementServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hotel Management Service API")
                        .description("Comprehensive API for managing hotels with services, pricing, and operational details")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Hotel Management Team")
                                .email("hotel@example.com")));
    }
}
