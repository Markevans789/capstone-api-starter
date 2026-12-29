package org.yearup.security;

import org.yearup.service.UserService;
import org.yearup.models.User;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Loads user information from the database
 * for Spring Security authentication.
 */
@Component("userDetailsService")
public class UserModelDetailsService implements UserDetailsService {

    private static final Logger log =
            LoggerFactory.getLogger(UserModelDetailsService.class);

    private final UserService userService;

    // Constructor
    public UserModelDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String login) {

        // Step 1: Check if username is empty
        if (login == null || login.trim().isEmpty()) {
            throw new UsernameNotFoundException("Username cannot be empty");
        }

        // Step 2: Convert username to lowercase
        String lowercaseLogin = login.trim().toLowerCase(Locale.ROOT);

        log.debug("Authenticating user '{}'", lowercaseLogin);

        // Step 3: Find user in database
        User user = userService.getByUserName(lowercaseLogin);

        // Step 4: Check if user exists
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        // Step 5: Return Spring Security user
        return createSpringSecurityUser(user);
    }

    private UserDetails createSpringSecurityUser(User user) {

        // Step 6: Check if account is activated
        if (!user.isActivated()) {
            log.warn("Login attempt for inactive account");

            throw new UserNotActivatedException(
                    "User account is not activated"
            );
        }

        // Step 7: Get user roles and permissions
        List<GrantedAuthority> grantedAuthorities =
                user.getAuthorities()
                        .stream()
                        .map(authority ->
                                new SimpleGrantedAuthority(authority.getName()))
                        .collect(Collectors.toList());

        // Step 8: Create Spring Security user
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                grantedAuthorities
        );
    }
}