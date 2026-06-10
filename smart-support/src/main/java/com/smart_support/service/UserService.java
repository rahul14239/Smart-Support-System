package com.smart_support.service;

import com.smart_support.customexception.AlreadyExistsException;
import com.smart_support.customexception.BadCredentialsException;
import com.smart_support.customexception.UserNotFoundException;
import com.smart_support.dto.RequestLogin;
import com.smart_support.dto.RequestRegister;
import com.smart_support.entity.User;
import com.smart_support.repository.UserRepository;
import com.smart_support.security.JwtProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;
    private final BCryptPasswordEncoder passwordEncoder;

    public String register(RequestRegister register) {
        userRepository.findByEmail(register.getEmail())
                .ifPresent(user -> {
                            throw new AlreadyExistsException("Email '" + register.getEmail() + "' is already registered.");
                        });


        User newUser = new User();
        newUser.setName(register.getName());
        newUser.setPassword(passwordEncoder.encode(register.getPassword()));
        newUser.setEmail(register.getEmail());

        userRepository.save(newUser);

        return "User Registerd Successfully";

    }

    public String login(@Valid RequestLogin login) {

        User user = userRepository.findByEmail(login.getEmail())
                .orElseThrow(()->new UserNotFoundException("User Not Found with the email "+login.getEmail()+" ."));

        if (!passwordEncoder.matches(login.getPassword(), user.getPassword())){
            throw new BadCredentialsException("Password is incorrect!");
        }

        return jwtProvider.generateToken(login.getEmail());




    }


}
