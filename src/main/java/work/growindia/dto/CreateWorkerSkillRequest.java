package work.growindia.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class CreateWorkerSkillRequest {

    @NotNull
    private UUID workerProfileId;

    @NotNull
    private List<SkillItem> skills;

    @Getter
    @Setter
    public static class SkillItem {

        private UUID problemId;       // For skill/service
        private UUID subCategoryId;   // For daily job

        @DecimalMin("0.0")
        private BigDecimal price;

        @DecimalMin("0.0")
        private BigDecimal dailyRate;
    }
}
