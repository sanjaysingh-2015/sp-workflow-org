package com.spworkflow.org.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vw_users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"userRoles", "userType"}) // 👈 important
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String orgazinationCode;
    private String code;
    private String firstName;
    private String lastName;
    private String email;
    private String mobileNo;
    private String passwordHash;
    private String status;

    private String createdBy;
    private LocalDateTime createdDt;
    private String modifiedBy;
    private LocalDateTime modifiedDt;

    @ManyToOne(fetch = FetchType.LAZY) // 👈 keep lazy
    @JoinColumn(name = "user_type_id", referencedColumnName = "id")
    private UserType userType;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY) // 👈 keep lazy
    private List<UserRole> userRoles = new ArrayList<>();
}

