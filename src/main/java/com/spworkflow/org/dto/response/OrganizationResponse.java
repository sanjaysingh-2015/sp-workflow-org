package com.spworkflow.org.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationResponse {
    private String code;
    private String name;
    private String address;
    private LocalDateTime activeOn;
    private LocalDateTime expiringOn;
    private String status;
}
