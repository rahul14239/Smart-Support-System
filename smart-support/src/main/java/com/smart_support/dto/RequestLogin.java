package com.smart_support.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class RequestLogin {

    @NotBlank(message = "email should not Blank")
    @Email
    private String email;

    @NotBlank(message = "Password should not blank")
    @Size(min = 6,message = "Password must be at least 6 characters long. ")
    private String password;
}
