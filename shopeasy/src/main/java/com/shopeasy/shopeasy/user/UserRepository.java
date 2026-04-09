package com.shopeasy.shopeasy.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    //find user by email -used in login
    Optional<User> findByEmail(String email);

    //check if email already exists -used in register
    boolean existsByEmail(String email);



}
