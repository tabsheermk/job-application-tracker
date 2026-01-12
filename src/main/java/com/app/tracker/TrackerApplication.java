package com.app.tracker;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TrackerApplication {
	public static void main(String[] args) {
		System.out.println("Hello, World!");
		SpringApplication.run(TrackerApplication.class, args);
	}
	 @Bean
    ApplicationRunner h2Check(ApplicationContext ctx) {
        return args -> {
            System.out.println("H2Console bean: " + ctx.containsBean("h2Console"));
        };
    }
}
