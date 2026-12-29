package org.yearup.security;

import org.springframework.security.core.AuthenticationException;

/**
 * Custom exception thrown when a user
 * tries to log in with an inactive account.
 */
public class UserNotActivatedException extends AuthenticationException {

    private static final long serialVersionUID = -1126699074574529145L;

    // Constructor
    public UserNotActivatedException(String message) {
        super(message);
    }

    // Optional constructor for handling an underlying error
    public UserNotActivatedException(String message, Throwable cause) {
        super(message, cause);
    }
}
