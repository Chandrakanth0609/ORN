package com.ORN.orn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class OrnApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrnApplication.class, args);
	}

}
