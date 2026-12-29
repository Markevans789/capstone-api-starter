package org.yearup.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "profiles")
public class Profile
{
    @Id
    @Column(name = "user_id")
    private int userId;

    @NotBlank(message = "First name is required")
    @Column(name = "first_name")
    private String firstName = "";

    @NotBlank(message = "Last name is required")
    @Column(name = "last_name")
    private String lastName = "";

    @Column(name = "phone")
    private String phone = "";

    @Email(message = "Please enter a valid email address")
    @Column(name = "email")
    private String email = "";

    @Column(name = "address")
    private String address = "";

    @Column(name = "city")
    private String city = "";

    @Column(name = "state")
    private String state = "";

    @Column(name = "zip")
    private String zip = "";



