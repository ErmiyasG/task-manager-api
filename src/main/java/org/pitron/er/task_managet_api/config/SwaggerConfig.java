package org.pitron.er.task_managet_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        final String securitySchemeName = "Bearer Authentication";

        return new OpenAPI()

                .info(

                        new Info()

                                .title("Task Manager API")

                                .version("1.0")

                                .description("Secure Task Management REST API")

                                .contact(

                                        new Contact()

                                                .name("Er Pitron")
                                )
                )

                .addSecurityItem(

                        new SecurityRequirement()

                                .addList(securitySchemeName)
                )

                .schemaRequirement(

                        securitySchemeName,

                        new SecurityScheme()

                                .name(securitySchemeName)

                                .type(SecurityScheme.Type.HTTP)

                                .scheme("bearer")

                                .bearerFormat("JWT")
                );

    }

}