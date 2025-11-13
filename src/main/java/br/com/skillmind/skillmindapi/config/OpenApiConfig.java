package br.com.skillmind.skillmindapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SkillMind API - Global Solution 2025")
                        .version("1.0.0")
                        .description("""
                                API RESTful para plataforma de capacitação profissional.
                                
                                Preparando profissionais para o futuro do trabalho (2030+).
                                
                                Funcionalidades:
                                - Gerenciamento de usuários
                                - Trilhas de aprendizado personalizadas
                                - Sistema de inscrições e progresso
                                
                                """)
                        .contact(new Contact()
                                .name("Equipe SkillMind - FIAP")
                                )
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}