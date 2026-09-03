package com.hackathon.claimsfraud.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringdocConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Claims Fraud Detection System REST API")
                        .version("1.0.0")
                        .description("Real-Time Insurance Claims Validation & Fraud Detection Engine API for GenAI Use Case Hackathon")
                        .contact(new Contact()
                                .name("GenAI Hackathon Team")
                                .email("investigations@insurance-claims.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }
}
