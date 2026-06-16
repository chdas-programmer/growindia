package work.growindia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record CreateBookingRequest(

        @NotNull UUID customerId,
        @NotNull UUID workerId,
        @NotNull UUID categoryId,
        @NotNull UUID subCategoryId,

        @NotNull LocalDate scheduledDate,
        @NotNull LocalTime scheduledTime,

        @NotBlank String address,
        String notes,

        @NotNull BigDecimal totalPrice,
        @NotNull BigDecimal advanceAmount
) {}
