package com.spworkflow.org.utils;

import com.spworkflow.org.dto.response.ApiSuccess;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public class ResponseUtils {
    public static ResponseEntity<ApiSuccess> buildResponse(HttpStatus status, Object body, String message, String path) {
        ApiSuccess success = ApiSuccess.builder()
                .timestamp(LocalDateTime.now())
                .status(status.value())
                .body(body)
                .message(message)
                .path(path)
                .build();
        return new ResponseEntity<>(success, status);
    }
}
