package com.lap.solo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HrmsTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(HrmsTestApplication.class, args);
	}

}
