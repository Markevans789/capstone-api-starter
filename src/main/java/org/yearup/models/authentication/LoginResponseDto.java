package org.yearup.models.authentication;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.yearup.models.User;

/*
 * DTO stands for Data Transfer Object.
 *
 * This class sends the authentication token
 * and user information back to the client
 * after a successful login.
 */
public class LoginResponseDto {

    private String token;
    private User user;

    // Constructor
    public LoginResponseDto(String token, User user) {
        this.token = token;
        this.user = user;
    }

    // Get the authentication token
    @JsonProperty("token")
    public String getToken() {
        return token;
    }

    // Set the authentication token
    public void setToken(String token) {
        this.token = token;
    }

    // Get the logged-in user
    @JsonProperty("user")
    public User getUser() {
        return user;
    }

    // Set the logged-in user
    public void setUser(User user) {
        this.user = user;
    }
}