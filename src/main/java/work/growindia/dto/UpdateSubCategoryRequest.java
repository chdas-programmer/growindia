package work.growindia.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateSubCategoryRequest {

    @NotBlank
    private String name;

    private Boolean active;
}
