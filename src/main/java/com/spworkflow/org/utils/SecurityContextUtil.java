package com.spworkflow.org.utils;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.spworkflow.org.config.CustomUserDetails;
import com.spworkflow.org.dto.response.LoggedInUserResponse;

import com.spworkflow.org.entities.User;
import com.spworkflow.org.repositories.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SecurityContextUtil {

    private static final Logger logger = LoggerFactory.getLogger(SecurityContextUtil.class);

    private final UserRepository userRepository; // 👈 to fetch User entity

    /**
     * Get Authorization header for forwarding
     */
    public static HttpHeaders getBearerTokenHeader() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.ACCEPT, MediaType.ALL_VALUE);

        ServletRequestAttributes reqAttributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (reqAttributes != null) {
            String bearerToken = reqAttributes.getRequest().getHeader(HttpHeaders.AUTHORIZATION);
            if (bearerToken != null) {
                headers.set(HttpHeaders.AUTHORIZATION, bearerToken);
            }
        }
        return headers;
    }

    /**
     * Get currently logged-in user details (from JWT / SecurityContext)
     */
    public LoggedInUserResponse getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            logger.warn("No authenticated user found in security context");
            return null;
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof CustomUserDetails customUserDetails) {
            User user = customUserDetails.getUser();

            // Map entity to response DTO
            return LoggedInUserResponse.builder()
                    .id(user.getId())
                    .email(user.getEmail())
                    .firstName(user.getFirstName())
                    .lastName(user.getLastName())
                    .roles(user.getUserRoles().stream()
                            .map(ur -> ur.getRole().getCode())
                            .collect(Collectors.toSet()))
                    .status(user.getStatus())
                    .build();
        }

        logger.warn("Principal is not CustomUserDetails, actual type: {}", principal.getClass());
        return null;
    }
}

