package com.batch_processing.db_clean;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableJpaAuditing 
public class DbCleanApplication {

	public static void main(String[] args) {
		SpringApplication.run(DbCleanApplication.class, args);
	}

}
