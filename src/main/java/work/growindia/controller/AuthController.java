package work.growindia.controller;



import work.growindia.dto.AuthResponse;
import work.growindia.dto.LoginRequest;
import work.growindia.dto.SignupRequest;
import work.growindia.entity.UserAccount;
import work.growindia.service.UserAccountService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserAccountService userAccountService;

    @PostMapping("/signup")
    public AuthResponse signup(@RequestBody SignupRequest request) {
        return userAccountService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return userAccountService.authenticate(request);
    }

}



