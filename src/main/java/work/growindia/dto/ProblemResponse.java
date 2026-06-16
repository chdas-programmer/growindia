package work.growindia.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProblemResponse(
        UUID id,
        String title,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String description,
        Boolean active
) {}
