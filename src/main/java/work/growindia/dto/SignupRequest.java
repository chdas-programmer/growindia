package work.growindia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {

    @NotBlank
    @Size(min = 10, max = 10)
    private String phoneNumber;
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @NotBlank
    private String role; // CUSTOMER or WORKER
}
