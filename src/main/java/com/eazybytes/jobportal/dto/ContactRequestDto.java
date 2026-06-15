package com.eazybytes.jobportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.io.Serializable;

public record ContactRequestDto(

        @NotBlank(message = "Email must not be blank")
        @Email(message = "InValid Email Address")
        String email,

        @NotBlank(message = "Message must not be blank")
        @Size(min = 5,max = 500, message = "Message should be between 5:500")
        String message,

        @NotBlank(message = "Name must not be blank")
        String name,

        @NotBlank(message = "Subject must not be blank")
        String subject,

        @NotBlank(message = "User type must not be blank")
        @Pattern(regexp = "Job Seeker|Employer|Other",message = "Type not good")
        String userType

) implements Serializable {
}
