package com.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(info = @Info(title = "Demo API", version = "v1", description = "Demo API for Swagger springboot"))
@SpringBootApplication
public class ChaitanyaSpringboot1Application {

	public static void main(String[] args) {
		SpringApplication.run(ChaitanyaSpringboot1Application.class, args);
	}

}
