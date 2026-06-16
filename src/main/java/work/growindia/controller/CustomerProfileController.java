package work.growindia.controller;
import work.growindia.dto.AddAddressRequest;
import work.growindia.dto.CreateCustomerProfileRequest;
import work.growindia.dto.CustomerProfileResponse;
import work.growindia.service.CustomerProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import  com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerProfileController {



    private final CustomerProfileService customerProfileService;

    // ------------------------------------------------
    // CREATE CUSTOMER PROFILE (with multiple addresses)
    // ------------------------------------------------
    @PostMapping("/{userId}/profile")
    public CustomerProfileResponse createProfile(
            @PathVariable UUID userId,
            @RequestBody @Valid CreateCustomerProfileRequest request) {

        return customerProfileService.createProfile(userId, request);
    }

    // ------------------------------------------------
    // GET CUSTOMER PROFILE
    // ------------------------------------------------
    @GetMapping("/{userId}/profile")
    public CustomerProfileResponse getProfile(
            @PathVariable UUID userId) {

        return customerProfileService.getByUser(userId);
    }

    // ------------------------------------------------
    // ADD ADDRESS LATER (JSONB)
    // ------------------------------------------------
    @PostMapping("/{userId}/addresses")
    public CustomerProfileResponse addAddress(
            @PathVariable UUID userId,
            @RequestBody @Valid AddAddressRequest request) {

        return customerProfileService.addAddress(userId, request);
    }
}
