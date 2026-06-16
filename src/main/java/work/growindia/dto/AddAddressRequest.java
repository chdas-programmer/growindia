package work.growindia.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddAddressRequest {

    @NotBlank
    private String label;        // Home, Office

    @NotBlank
    private String addressLine;

    private Double latitude;
    private Double longitude;

    private boolean makeDefault;
}

