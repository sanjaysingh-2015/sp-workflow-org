package com.spworkflow.org.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoggedInUserResponse {
    private Integer id;
    private String email;
    private String firstName;
    private String lastName;
    private Set<String> roles;
    private String status;
}

