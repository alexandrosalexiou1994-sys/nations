package com.example.nations;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.nations.repo")   // tells MyBatis where to find mappers
public class NationsApiApplication {
	public static void main(String[] args) {
		SpringApplication.run(NationsApiApplication.class, args);
	}
}
