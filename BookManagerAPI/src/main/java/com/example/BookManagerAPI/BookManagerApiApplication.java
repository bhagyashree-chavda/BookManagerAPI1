package com.example.BookManagerAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BookManagerApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookManagerApiApplication.class, args);
	}

}
