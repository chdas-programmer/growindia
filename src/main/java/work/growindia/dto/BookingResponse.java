package work.growindia.dto;

import work.growindia.entity.BookingStatus;
import work.growindia.entity.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record BookingResponse(
        UUID id,
        UUID workerId,
        UUID customerId,
        LocalDate scheduledDate,
        LocalTime scheduledTime,
        BigDecimal totalPrice,
        BigDecimal advanceAmount,
        BigDecimal remainingAmount,
        BookingStatus status,
        PaymentStatus paymentStatus
) {}
