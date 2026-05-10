package com.example.TaskManagementToolss;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.example.TaskManagementTool")
@EntityScan(basePackages = "com.example.TaskManagementTool.Entity")
@EnableJpaRepositories(basePackages = "com.example.TaskManagementTool.Repository")
public class TaskManagementToolssApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskManagementToolssApplication.class, args);
	}

}
