package com.wms.customer.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @JsonProperty("name")
    @NotBlank private String name;
    @JsonProperty("email")
    @Email @NotBlank private String email;
    @JsonProperty("password")
    @NotBlank private String password;
    @JsonProperty("address")
    @NotBlank private String address;
    @JsonProperty("birth")
    @NotNull private LocalDate dob;
}

