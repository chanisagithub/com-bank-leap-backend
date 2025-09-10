package com.paymedia.commercialleap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class CommercialleapApplication {

	public static void main(String[] args) {
		SpringApplication.run(CommercialleapApplication.class, args);
	}

}
