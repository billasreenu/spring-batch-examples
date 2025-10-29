package com.billa.batch.xml;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableBatchProcessing
public class SpringBatchXmlApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBatchXmlApplication.class, args);

	}

}
