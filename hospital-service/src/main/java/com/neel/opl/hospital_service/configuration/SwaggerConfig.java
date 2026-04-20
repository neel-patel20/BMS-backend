package com.neel.opl.hospital_service.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI AuthOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hospital API")
                        .version("1.0")
                        .description("API documentation for HospitalService"));
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}