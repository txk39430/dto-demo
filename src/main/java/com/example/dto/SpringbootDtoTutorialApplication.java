package com.example.dto;

import com.example.dto.model.Location;
import com.example.dto.model.User;
import com.example.dto.repository.LocationRepository;
import com.example.dto.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringbootDtoTutorialApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootDtoTutorialApplication.class, args);
    }

    @Bean
    public CommandLineRunner demoData(LocationRepository locationRepository, UserRepository userRepository) {
        return args -> {
            Location location = new Location();
            location.setPlace("Pune");
            location.setLongitude(18.5204);
            location.setLatitude(73.8567);
            locationRepository.save(location);

            User user1 = new User();
            user1.setFirstName("Tejaswini");
            user1.setLastName("Kolluru");
            user1.setEmail("tej@gmail.com");
            user1.setPassword("password123");
            user1.setLocation(location);
            userRepository.save(user1);

            User user2 = new User();
            user2.setFirstName("John");
            user2.setLastName("Doe");
            user2.setEmail("john@gmail.com");
            user2.setPassword("password456");
            user2.setLocation(location);
            userRepository.save(user2);
        };
    }
}
