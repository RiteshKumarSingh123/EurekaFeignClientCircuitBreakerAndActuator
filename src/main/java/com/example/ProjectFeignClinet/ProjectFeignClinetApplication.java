package com.example.ProjectFeignClinet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ProjectFeignClinetApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectFeignClinetApplication.class, args);
	}

}
