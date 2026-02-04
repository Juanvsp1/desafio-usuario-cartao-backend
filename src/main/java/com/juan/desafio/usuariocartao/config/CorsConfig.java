package com.juan.desafio.usuariocartao.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuração global de CORS da aplicação.
 *
 * Responsável por permitir que o frontend (Angular)
 * consiga acessar a API sem bloqueios de segurança do navegador.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    /**
     * Define as regras de CORS para toda a aplicação.
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Aplica para todos os endpoints
                .allowedOrigins("http://localhost:4200") // Frontend Angular
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Métodos permitidos
                .allowedHeaders("*") // Permite todos os headers
                .allowCredentials(true); // Permite envio de cookies / credenciais
    }
}
