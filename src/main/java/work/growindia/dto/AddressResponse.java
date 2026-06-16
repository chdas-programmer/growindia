package work.growindia.dto;



import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AddressResponse {

    private String id;
    private String label;
    private String addressLine;
    private Double latitude;
    private Double longitude;
    private boolean isDefault;
}

