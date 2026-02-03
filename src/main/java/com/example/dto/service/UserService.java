package com.example.dto.service;

import com.example.dto.dto.UserCreateDTO;
import com.example.dto.dto.UserLocationDTO;
import com.example.dto.model.Location;
import com.example.dto.model.User;
import com.example.dto.repository.LocationRepository;
import com.example.dto.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final LocationRepository locationRepository;
    private final ModelMapper modelMapper;

    public UserService(UserRepository userRepository, LocationRepository locationRepository) {
        this.userRepository = userRepository;
        this.locationRepository = locationRepository;

        this.modelMapper = new ModelMapper();
        this.modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
    }

    public List<UserLocationDTO> getAllUserLocations() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }
    public UserLocationDTO createUserFromLocationDTO(UserLocationDTO dto) {

        // Create Location
        Location location = new Location();
        location.setPlace(dto.getPlace());
        location.setLongitude(dto.getLongitude());
        location.setLatitude(dto.getLatitude());

        locationRepository.save(location);

        // Create User
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setLocation(location);

        User saved = userRepository.save(user);

        // Return response
        dto.setUserId(saved.getUserId());
        return dto;
    }


    public UserLocationDTO createUser(UserCreateDTO dto) {
        Location location = locationRepository.findById(dto.getLocationId())
                .orElseThrow(() -> new IllegalArgumentException("Location not found: " + dto.getLocationId()));

        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setLocation(location);

        User saved = userRepository.save(user);
        return convertEntityToDto(saved);
    }

    private UserLocationDTO convertEntityToDto(User user) {
        UserLocationDTO userLocationDTO = modelMapper.map(user, UserLocationDTO.class);
        userLocationDTO.setPlace(user.getLocation().getPlace());
        userLocationDTO.setLongitude(user.getLocation().getLongitude());
        userLocationDTO.setLatitude(user.getLocation().getLatitude());
        return userLocationDTO;
    }

}
