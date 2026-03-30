package com.hospital.manutencao.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title("API Gestão de Manutenção Hospitalar")
                .version("1.0.0")
                .description("API RESTful com autenticação JWT para chamados de manutenção"));
    }
}
