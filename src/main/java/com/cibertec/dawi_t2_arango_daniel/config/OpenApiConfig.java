package com.cibertec.dawi_t2_arango_daniel.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI docentesOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de Docentes")
                        .description("API REST para realizar operaciones CRUD de docentes.")
                        .version("1.0.0"))
                .servers(List.of(new Server()
                        .url("http://localhost:8080/api/v1")
                        .description("Servidor Local")));
    }
}
