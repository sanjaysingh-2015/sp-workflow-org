package com.spworkflow.org.config;

import com.spworkflow.org.entities.User;

import java.util.Date;

public interface JwtService {
    String generateToken(User user);

    String generateRefreshToken(User user);

    boolean isTokenValid(String token, User user);

    boolean isValidRefreshToken(String token);

    String extractUsername(String token);

    Date extractExpiration(String token);
}

