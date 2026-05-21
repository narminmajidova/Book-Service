package com.libraryapp.libraryapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableCaching
@EnableFeignClients
@SpringBootApplication
public class LibraryAppAplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryAppAplication.class, args);
	}
}