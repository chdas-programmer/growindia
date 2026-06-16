package work.growindia.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class SubCategoryResponse {

    private UUID id;
    private String name;
    private Boolean active;

    private UUID categoryId;
    private String categoryName;
}
