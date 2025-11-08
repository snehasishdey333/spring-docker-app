package com.java_spring_docker.spring_docker.repository;

import com.java_spring_docker.spring_docker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
