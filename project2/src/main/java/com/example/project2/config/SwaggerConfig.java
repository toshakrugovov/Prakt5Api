package com.example.project2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Advanced REST API - Student & Order Management")
                        .version("2.0.0")
                        .description("Полнофункциональный REST API с аутентификацией JWT, асинхронными операциями, валидацией данных и управлением заказами. " +
                                   "Поддерживает CRUD операции для студентов, курсов и заказов с ролевой авторизацией.")
                        .contact(new Contact()
                                .name("API Development Team")
                                .email("admin@example.com")
                                .url("https://github.com/example/project2"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8888")
                                .description("Development Server")
                ));
    }
}
