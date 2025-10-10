package fr.sandro642.github.springboot.OpenAPI;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Mon API SpringBoot Cours 2025")
                        .version("1.0.0")
                        .description("Documentation de mon API RESTful pour la gestion des utilisateurs")
                        .contact(new Contact()
                                .name("Ton Nom")
                                .email("ton@email.com")
                                .url("https://tonsite.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(Arrays.asList(
                        new Server().url("http://localhost:8080").description("Serveur de développement"),
                        new Server().url("https://api.monsite.com").description("Serveur de production"),
                        new Server().url("https://post-prod.systemsolutiongroup.xyz").description("Serveur Post Prod"),
                ));
    }
}
