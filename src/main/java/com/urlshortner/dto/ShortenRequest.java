package com.urlshortner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data

public class ShortenRequest {
    // Declare the variable taht user can use -->
    @NotBlank(message = "URL can not be Null")
    @Pattern(regexp="^(https?://).*" , message = "Url must start with http:// or https://")
    private String originalUrl;
    private String customCode;

}
