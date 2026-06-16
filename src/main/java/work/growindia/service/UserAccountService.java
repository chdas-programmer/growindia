package work.growindia.service;

import work.growindia.security.JwtService;
import work.growindia.dto.AuthResponse;
import work.growindia.dto.LoginRequest;
import work.growindia.dto.SignupRequest;
import work.growindia.entity.UserAccount;
import work.growindia.entity.Role;
import work.growindia.repository.UserAccountRepository;


import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAccountService {

    private final UserAccountRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    // ---------------- REGISTER ----------------
    public AuthResponse register(SignupRequest request) {

        if (repository.findByPhoneNumber(request.getPhoneNumber()).isPresent()) {
            throw new RuntimeException("User already exists with this phone number");
        }

        Role role;
        try {
            role = Role.valueOf(request.getRole());
        } catch (Exception e) {
            throw new RuntimeException("Invalid role provided");
        }

        UserAccount user = new UserAccount();
        user.setPhoneNumber(request.getPhoneNumber());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);

        repository.save(user);

        String token = jwtService.generateToken(
                user.getId().toString(),
                user.getRole()
        );

        return new AuthResponse(token, user.getRole().name());
    }

    // ---------------- LOGIN ----------------
    public AuthResponse authenticate(LoginRequest request) {

        UserAccount user = repository.findByPhoneNumber(request.getPhoneNumber())
                .orElseThrow(() ->
                        new RuntimeException("User not found with phone number")
                );

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid phone number or password");
        }

        String token = jwtService.generateToken(
                user.getId().toString(),
                user.getRole()
        );

        return new AuthResponse(token, user.getRole().name());
    }
}
