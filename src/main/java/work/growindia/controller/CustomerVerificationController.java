package work.growindia.controller;

import work.growindia.dto.CustomerVerificationResponse;
import work.growindia.dto.SubmitCustomerVerificationRequest;
import work.growindia.service.CustomerVerificationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerVerificationController {

    private final CustomerVerificationService customerVerificationService;

    // ------------------------------------------------
    // SUBMIT VERIFICATION (Customer uploads document)
    // ------------------------------------------------
    @PostMapping("/{customerProfileId}/verification")
    public CustomerVerificationResponse submitVerification(
            @PathVariable UUID customerProfileId,
            @RequestBody @Valid SubmitCustomerVerificationRequest request
    ) {
        return customerVerificationService.submitVerification(customerProfileId, request);
    }

    // ------------------------------------------------
    // GET CURRENT VERIFICATION STATUS
    // ------------------------------------------------
    @GetMapping
    public CustomerVerificationResponse getVerificationStatus(
            @PathVariable UUID customerProfileId
    ) {
        return customerVerificationService.getCurrentVerification(customerProfileId);
    }
}
