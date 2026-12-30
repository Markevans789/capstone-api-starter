package org.yearup.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.yearup.models.User;
import org.yearup.repository.UserRepository;

import java.util.List;

@Service
public class UserService
{
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // Get all users
    public List<User> getAll()
    {
        return userRepository.findAll();
    }

    // Get a user by their ID
    public User getUserById(int userId)
    {
        return userRepository.findById(userId).orElse(null);
    }

    // Get a user by username
    public User getByUserName(String username)
    {
        return userRepository.findByUsername(username);
    }

    // Get a user's ID using their username
    public int getIdByUsername(String username)
    {
        User user = getByUserName(username);

        if (user == null)
        {
            return -1;
        }

        return user.getId();
    }

    // Check if a username already exists
    public boolean exists(String username)
    {
        return userRepository.existsByUsername(username);
    }

    // Create a new user
    public User create(User user)
    {
        if (user == null)
        {
            throw new IllegalArgumentException("User cannot be null");
        }

        if (user.getUsername() == null ||
                user.getUsername().isBlank())
        {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        if (user.getPassword() == null ||
                user.getPassword().isBlank())
        {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        if (exists(user.getUsername()))
        {
            throw new IllegalArgumentException("Username already exists");
        }

        // Encrypt password before saving
        String encryptedPassword =
                passwordEncoder.encode(user.getPassword());

        user.setPassword(encryptedPassword);

        // Save user to database
        return userRepository.save(user);
    }
}
