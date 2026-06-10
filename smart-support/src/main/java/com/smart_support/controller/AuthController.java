package com.smart_support.controller;

import com.smart_support.dto.AuthResponse;
import com.smart_support.dto.RequestLogin;
import com.smart_support.dto.RequestRegister;
import com.smart_support.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/hello")
    public String greet(){
        return "Good Morning";
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RequestRegister register){

        return userService.register(register);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody RequestLogin login){
        String token = userService.login(login);
        return new AuthResponse(token);
    }


}
