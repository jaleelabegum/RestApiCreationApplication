package com.example.RestApiCreation.Implementation;

import com.example.RestApiCreation.Entity.UserDetails;
import com.example.RestApiCreation.Repository.UserRepository;
import com.example.RestApiCreation.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class UserImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    //@Transactional
    public UserDetails saveUser(UserDetails userDetails) {
        userDetails.setId(null);
        userRepository.save(userDetails);
        return userDetails;
    }

    @Override
    public Optional<UserDetails> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public List<UserDetails> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserDetails updateUser(UserDetails userDetails) {
        Optional<UserDetails> existingUserOpt = userRepository.findById(userDetails.getId());

        if (existingUserOpt.isPresent()) {
            UserDetails existingUser = existingUserOpt.get();

            // Update fields
            existingUser.setName(userDetails.getName());
            existingUser.setEmail(userDetails.getEmail());
            existingUser.setPassword(userDetails.getPassword());

            // Save and return updated user
            return userRepository.save(existingUser);
        } else {
            // You can throw an exception or return null, based on your needs
            throw new RuntimeException("User with ID " + userDetails.getId() + " not found");
        }
    }

    @Override
    public String deleteUserById(Integer id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "User with ID " + id + " deleted successfully.";
        }
        return "User with ID " + id + " not found.";
    }



}
