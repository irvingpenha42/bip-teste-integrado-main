package com.example.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API Beneficiários")
                .description("API REST para gerenciamento de beneficiários com transferências seguras")
                .version("1.0.0")
                .contact(new Contact()
                    .name("Desenvolvimento")
                    .email("irving.penha@gmail.com"))
            );
    }
}

