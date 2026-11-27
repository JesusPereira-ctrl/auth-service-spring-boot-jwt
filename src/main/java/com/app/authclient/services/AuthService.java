package com.app.authclient.services;

import com.app.authclient.dtos.request.LoginUserDto;
import com.app.authclient.dtos.request.RegisterUserDto;
import com.app.authclient.dtos.response.AuthMeResponse;
import com.app.authclient.dtos.response.TokenResponse;
import com.app.authclient.exceptions.custom.DuplicateValueException;
import com.app.authclient.persistence.entities.UserEntity;
import com.app.authclient.persistence.repositories.UserRepository;
import com.app.authclient.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public TokenResponse register(RegisterUserDto registerUserDto) {
        if (userRepository.existsByEmail(registerUserDto.email())) {
            throw new DuplicateValueException("The email is already registered.");
        }

        UserEntity userEntity = UserEntity.builder()
                .firstName(registerUserDto.firstName())
                .lastName(registerUserDto.lastName())
                .email(registerUserDto.email())
                .password(passwordEncoder.encode(registerUserDto.password()))
                .build();

        userEntity = userRepository.save(userEntity);

        String email = userEntity.getEmail();
        String password = registerUserDto.password();

        Authentication authentication = new UsernamePasswordAuthenticationToken(email, password, List.of());

        return new TokenResponse(
                "Bearer",
                jwtUtil.createToken(authentication),
                "User created successfully",
                true
        );
    }

    @Transactional(readOnly = true)
    public TokenResponse login(LoginUserDto loginUserDto) {
        UserEntity userEntity = userRepository.findByEmail(loginUserDto.email())
                .orElseThrow(() -> new UsernameNotFoundException("Invalid email or password."));

        if (!passwordEncoder.matches(loginUserDto.password(), userEntity.getPassword())) {
            throw new BadCredentialsException("Invalid email or password.");
        }

        String email = userEntity.getEmail();
        String password = userEntity.getPassword();

        Authentication authentication = new UsernamePasswordAuthenticationToken(email, password, List.of());

        return new TokenResponse(
                "Bearer",
                jwtUtil.createToken(authentication),
                "Login successfully",
                true
        );
    }

    @Transactional(readOnly = true)
    public AuthMeResponse authMe(String email) {
        UserEntity userEntity = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found."));

        return new AuthMeResponse(
                userEntity.getFirstName(),
                userEntity.getLastName(),
                userEntity.getEmail(),
                userEntity.getCreatedAt(),
                userEntity.getUpdatedAt()
        );
    }
}
