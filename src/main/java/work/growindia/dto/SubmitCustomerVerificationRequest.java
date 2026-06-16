package work.growindia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubmitCustomerVerificationRequest {

    @NotNull
    private String documentType;   // AADHAAR, PAN

    @NotBlank
    private String documentNumber; // raw, only used transiently

    @NotBlank
    private String documentFrontUrl;

    private String documentBackUrl;
}
