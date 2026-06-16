package work.growindia.internal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressInternal {

    private String id;
    private String label;
    private String addressLine;
    private Double latitude;
    private Double longitude;
    private boolean isDefault;
}
