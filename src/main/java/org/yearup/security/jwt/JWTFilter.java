package org.yearup.security.jwt;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.util.StringUtils;
import org.springframework.web.filter.GenericFilterBean;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;

public class JWTFilter extends GenericFilterBean {

    // Logger for debugging
    private static final Logger LOG =
            LoggerFactory.getLogger(JWTFilter.class);

    // Header containing the JWT token
    public static final String AUTHORIZATION_HEADER = "Authorization";

    // Token provider handles JWT validation
    private final TokenProvider tokenProvider;

    // Constructor
    public JWTFilter(TokenProvider tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    @Override
    public void doFilter(
            ServletRequest servletRequest,
            ServletResponse servletResponse,
            FilterChain filterChain
    ) throws IOException, ServletException {

        HttpServletRequest request =
                (HttpServletRequest) servletRequest;

        // Get the JWT token from the request
        String jwt = resolveToken(request);

        // Get the requested API endpoint
        String requestURI = request.getRequestURI();

        try {

            // Check whether the JWT exists and is valid
            if (StringUtils.hasText(jwt)
                    && tokenProvider.validateToken(jwt)) {

                // Get authentication information
                Authentication authentication =
                        tokenProvider.getAuthentication(jwt);

                // Store authenticated user in security context
                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);

                LOG.debug(
                        "Authentication successful for user '{}', URI: {}",
                        authentication.getName(),
                        requestURI
                );

            } else {

            }
        }
    }
}
