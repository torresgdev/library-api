package com.library.bookshop.infrastructure.config;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de livros",
                version = "1.0",
                description = "API para gerenciamento de uma biblioteca de livros",
                contact = @Contact(
                        name = "Gabriel Torres",
                        email = "torresg.dev@gmail.com"
                )
        )
)
public class OpenApiConfig {
}
