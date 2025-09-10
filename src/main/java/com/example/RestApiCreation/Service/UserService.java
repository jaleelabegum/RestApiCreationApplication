package com.example.RestApiCreation.Service;

import com.example.RestApiCreation.Entity.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface UserService {

    UserDetails saveUser(UserDetails userDetails);

    Optional<UserDetails> getUserById(Integer id);

    List<UserDetails> getAllUsers();

    UserDetails updateUser(UserDetails userDetails);

    public String deleteUserById(Integer id);
}
