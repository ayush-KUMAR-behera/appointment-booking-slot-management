package com.ayush.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	 @Bean
	    public OpenAPI studentApi(){
	        return new OpenAPI()
	                .info(new Info()
	                        .title("Appointment Booking REST API ")
	                        .description("Spring Boot REST API for Booking appointment w.r.t TimeSlot")
	                        .version("1.0"));
	    }
}
