package com.example.RestApiCreation.Controller;

import com.example.RestApiCreation.Entity.UserDetails;
import com.example.RestApiCreation.Implementation.UserImpl;
import com.example.RestApiCreation.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Controller
public class UserApiController {

    @Autowired(required = true)
    private UserDetails userDetails;

    @Autowired
    private UserImpl impl;

    @PostMapping("/Adduser")
    public ResponseEntity<UserDetails> createUser(@RequestBody UserDetails userDetails) {
        UserDetails addUser = impl.saveUser(userDetails);
        return new ResponseEntity<>(userDetails, HttpStatus.CREATED);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Integer id) {
        Optional<UserDetails> user = impl.getUserById(id);

        if (user.isPresent()) {
            return ResponseEntity.ok(user.get()); // 200 OK with user details
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User with ID " + id + " not found"); // 404 Not Found
        }
    }

    @GetMapping("/allUsers")
    public ResponseEntity<List<UserDetails>> getAllUsers() {
        List<UserDetails> users = impl.getAllUsers();
        return new ResponseEntity<>(users,HttpStatus.OK);
    }

    @PutMapping("/user/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,@RequestBody UserDetails userDetails) {
        try {
            userDetails.setId(id);
            UserDetails updated = impl.updateUser(userDetails);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    @DeleteMapping("/userData/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable Integer id) {
        String result = impl.deleteUserById(id);
        return ResponseEntity.ok(result);
    }

}
