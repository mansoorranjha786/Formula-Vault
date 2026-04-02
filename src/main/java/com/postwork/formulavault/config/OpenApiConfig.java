package com.postwork.formulavault.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI formulaVaultOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("The Formula Vault API")
                        .description("""
                                Precision API for Creative Colorists at Midnight Mane Salon.
                                
                                This API serves as a digital recipe book for stylists, managing client profiles 
                                and their associated color formulas. Stylists can store precise chemical ratios, 
                                products used, and processing times to ensure consistent results across 
                                multi-month appointments.
                                
                                ## Key Features
                                - **Client Management**: Create, update, search, and manage client profiles
                                - **Formula Records**: Link detailed color formulas to clients with full chemical specifications
                                - **Product Search**: Search across all formulas by product name to track inventory impact
                                - **Data Integrity**: Validation ensures no orphaned formulas and consistent data formats
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Midnight Mane Technical Team")
                                .email("tech@midnightmane.com"))
                        .license(new License()
                                .name("Private - Internal Use Only")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Local Development Server")))
                .tags(List.of(
                        new Tag().name("Clients")
                                .description("Client profile management operations"),
                        new Tag().name("Formulas")
                                .description("Color formula record operations")));
    }
}