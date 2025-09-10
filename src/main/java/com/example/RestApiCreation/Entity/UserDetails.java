package com.example.RestApiCreation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user_details")
@Component
public class UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "Id",nullable = false)
    private Integer id;
    @Column(nullable = false,name = "Name")
    private String name;
    @Column(unique = true,name = "Email")
    private String email;
    @Column(nullable = false,name = "Password")
    private String password;

    //@Version // ✅ Enables version tracking
    //private int version;
}
