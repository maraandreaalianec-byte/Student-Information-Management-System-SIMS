package com.citucss.sims.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "users")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fullName;
    private String email;
    private String password;
    private String contactNumber;
    private String location;
    private String role;
    private String accountStatus;
    private LocalDate memberSince;
    private String profilePhoto;
}




