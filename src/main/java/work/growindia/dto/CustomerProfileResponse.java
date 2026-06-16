package work.growindia.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
@Builder
public class CustomerProfileResponse {

    private UUID id;
    private UUID userAccountId;
    private String fullName;
    private String city;
    private String area;

    // 🔥 MULTIPLE ADDRESSES RETURNED
    private List<?> addresses;

    private boolean isVerified;
}
