package com.paymedia.commercialleap.service;


import com.paymedia.commercialleap.dto.LoginRequest;
import com.paymedia.commercialleap.dto.UserResponse;
import com.paymedia.commercialleap.entity.User;
import com.paymedia.commercialleap.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@Slf4j

public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, UserRepository userRepository, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public LoginResult login(LoginRequest request) {
        log.info("Login Started---------------");
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );
        System.out.println("``````````````````````````````````````````"+authentication.toString());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // Generate the JWT
        assert userDetails != null;
        String token = jwtService.generateToken(userDetails);

        // Fetch user details to return in the response
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new IllegalStateException("User not found after successful login"));
        UserResponse userResponse = new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getCreatedAt()
        );

        return new LoginResult(token, userResponse);
    }

    public record LoginResult(String token, UserResponse userResponse) {}
}
