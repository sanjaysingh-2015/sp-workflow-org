package com.spworkflow.org.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiSuccess implements IApiResponse {
    private LocalDateTime timestamp;
    private int status;
    private Object body;
    private String message;
    private String path;
}

