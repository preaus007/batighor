package com.bookshop.batighor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class BatiGhorApplication {

	public static void main(String[] args) {
		SpringApplication.run(BatiGhorApplication.class, args);
	}

}
