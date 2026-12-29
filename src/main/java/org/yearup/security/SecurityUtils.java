package org.yearup.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public final class SecurityUtils {

    private static final Logger LOG =
            LoggerFactory.getLogger(SecurityUtils.class);

    // Prevent creating objects of this utility class
    private SecurityUtils() {
    }

    /**
     * Gets the username of the currently authenticated user.
     *
     * @return Optional containing the username,
     *         or empty if no authenticated user exists.
     */
    public static Optional<String> getCurrentUsername() {

        // Step 1: Get the current authentication
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        // Step 2: Check whether authentication exists
        if (authentication == null || !authentication.isAuthenticated()) {
            LOG.debug("No authenticated user found");
            return Optional.empty();
        }

        // Step 3: Get the authenticated user's information
        Object principal = authentication.getPrincipal();

        String username = null;

        if (principal instanceof UserDetails) {

            UserDetails userDetails = (UserDetails) principal;
            username = userDetails.getUsername();

        } else if (principal instanceof String) {

            username = (String) principal;
        }

        // Step 4: Ignore anonymous users
        if (username == null || username.equals("anonymousUser")) {
            LOG.debug("No valid username found");
            return Optional.empty();
        }

        // Step 5: Return the username
        LOG.debug("Authenticated username found: {}", username);

        return Optional.of(username);
    }
}