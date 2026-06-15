package com.eazybytes.jobportal.dto;


import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponseDto(
        String apiPath,
        int errorCode,
        String errorMessage,
        LocalDateTime errorTime,
        Map<String, String> fieldErrors

) {
}

