package com.tecnostore.product_service.infrastructure.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 🎯 CONFIGURACIÓN DE OPENAPI / SWAGGER
 *
 * Personaliza la documentación de la API
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Productos - Tecnostore")
                        .version("1.0")
                        .description("API para la gestión de productos en el catálogo de Tecnostore")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo")
                                .email("dev@tecnostore.com")
                                .url("https://tecnostore.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }
}