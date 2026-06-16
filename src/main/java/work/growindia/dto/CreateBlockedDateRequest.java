package work.growindia.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record CreateBlockedDateRequest(

        @NotNull
        UUID workerProfileId,

        @NotNull
        LocalDate blockedDate
) {}
