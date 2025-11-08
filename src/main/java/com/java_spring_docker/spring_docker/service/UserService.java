package com.java_spring_docker.spring_docker.service;

import com.java_spring_docker.spring_docker.dto.UserDTO;
import com.java_spring_docker.spring_docker.entity.User;
import com.java_spring_docker.spring_docker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> UserDTO.builder()
                        .id(user.getId())
                        .name(user.getName())
                        .email(user.getEmail())
                        .age(user.getAge())
                        .address(user.getAddress())
                        .build())
                .collect(Collectors.toList());
    }

    public UserDTO createUser(UserDTO userDTO) {
        User user = User.builder()
                .name(userDTO.getName())
                .email(userDTO.getEmail())
                .age(userDTO.getAge())
                .address(userDTO.getAddress())
                .build();

        User saved = userRepository.save(user);

        return UserDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .age(saved.getAge())
                .address(saved.getAddress())
                .build();
    }
}
