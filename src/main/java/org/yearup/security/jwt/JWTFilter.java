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

