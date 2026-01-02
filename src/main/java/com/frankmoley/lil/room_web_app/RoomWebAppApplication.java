package com.frankmoley.lil.room_web_app;

import com.frankmoley.lil.room_web_app.repository.RoomRepository;
import com.frankmoley.lil.room_web_app.repository.StaffRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RoomWebAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(RoomWebAppApplication.class, args);
	}

	@Bean
	public CommandLineRunner run(RoomRepository roomRepository, StaffRepository staffRepository){
		return args -> {
			System.out.println("****ROOMS****");
			roomRepository.findAll().forEach(System.out::println);
			System.out.println("****STAFF****");
			staffRepository.findAll().forEach(System.out::println);
		};
	}
}
