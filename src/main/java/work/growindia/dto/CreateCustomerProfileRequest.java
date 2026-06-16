package work.growindia.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateCustomerProfileRequest {

    private String fullName;
    private String city;
    private String area;
    private String preferredLanguage;

    // 🔥 MULTIPLE addresses at profile creation
    private List<AddAddressRequest> addresses;
}
