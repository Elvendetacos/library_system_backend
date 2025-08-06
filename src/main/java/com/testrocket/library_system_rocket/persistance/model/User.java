package com.testrocket.library_system_rocket.persistance.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class User {
    private Long userId;
    private String username;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String status;
    private Long roleId;
}
