package br.com.skilslmanager.springapi.api.auth.controllers;

import br.com.skilslmanager.springapi.api.auth.dtos.*;
import br.com.skilslmanager.springapi.api.auth.mappers.UserMapper;
import br.com.skilslmanager.springapi.core.repositories.UserRepository;
import br.com.skilslmanager.springapi.core.services.jwt.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthRestController {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody @Valid UserRequest userRequest) {
        log.info("Registering user: {}", userRequest.getEmail());
        var user = userMapper.toUser(userRequest);
        log.info("User mapped: {}", user);
        var passwordHash = passwordEncoder.encode(user.getPassword());
        user.setPassword(passwordHash);
        user = userRepository.save(user);
        log.info("User saved: {}", user);
        var userResponse = userMapper.toUserResponse(user);
        log.info("User response created: {}", userResponse);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }


    @PostMapping("/login")
    public TokenResponse login(@RequestBody @Valid LoginRequest loginRequest) {
            var userNamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword());
            authenticationManager.authenticate(userNamePasswordAuthenticationToken);

            return TokenResponse.builder()
                    .accessToken(jwtService.generatedAccessToken(loginRequest.getEmail()))
                    .refreshToken(jwtService.generateRefreshToken(loginRequest.getEmail()))
                    .build();
    }

    @PostMapping("/refresh")
    public TokenResponse refresh(@RequestBody @Valid RefreshRequest refreshRequest){
        var sub = jwtService.getSubFromRefreshToken(refreshRequest.getRefreshToken());

        return TokenResponse.builder()
                .accessToken(jwtService.generatedAccessToken(sub))
                .refreshToken(jwtService.generateRefreshToken(sub))
                .build();
    }
}
