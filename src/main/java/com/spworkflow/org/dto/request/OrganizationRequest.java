package com.spworkflow.org.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationRequest {
    private String code;
    private String name;
    private String address;
    private String status;
}
