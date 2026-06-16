package work.growindia.dto;

import java.time.LocalDate;
import java.util.UUID;

public record BlockedDateResponse(
        UUID id,
        LocalDate blockedDate
) {}
