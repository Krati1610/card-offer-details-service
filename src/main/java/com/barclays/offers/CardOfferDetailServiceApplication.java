package com.barclays.offers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class CardOfferDetailServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CardOfferDetailServiceApplication.class, args);
	}

	@Bean
	public  RestTemplate restTemplate() {

		return new RestTemplate();
	}

}
