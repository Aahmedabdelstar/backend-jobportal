package com.eazybytes.jobportal.dto;

import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;

public record ContactRequestDto(@NotBlank(message = "Email must not be blank") String email,
                                @NotBlank(message = "Message must not be blank") String message,
                                @NotBlank(message = "Name must not be blank") String name,
                                @NotBlank(message = "Subject must not be blank") String subject,
                                @NotBlank(message = "User type must not be blank") String userType) implements Serializable {
}
