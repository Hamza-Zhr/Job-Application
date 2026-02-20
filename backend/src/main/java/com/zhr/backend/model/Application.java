package com.zhr.backend.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Application {
    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String resumeFileName;

    private LocalDateTime submittedAt;
}
