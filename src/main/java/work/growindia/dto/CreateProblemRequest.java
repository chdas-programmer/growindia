package work.growindia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateProblemRequest(

        @NotBlank
        String title,

        @NotNull
        @DecimalMin("0.0")
        BigDecimal minPrice,

        @NotNull
        @DecimalMin("0.0")
        BigDecimal maxPrice,

        @NotNull
        String description,

        @NotNull
        UUID subCategoryId
) {}
