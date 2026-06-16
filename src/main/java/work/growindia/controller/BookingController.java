package work.growindia.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import work.growindia.dto.BookingResponse;
import work.growindia.dto.CreateBookingRequest;
import work.growindia.service.BookingService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @Valid @RequestBody CreateBookingRequest request) {

        return ResponseEntity.ok(
                bookingService.createBooking(request)
        );
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<BookingResponse>> getByWorker(
            @PathVariable UUID workerId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByWorker(workerId)
        );
    }

    @PatchMapping("/{bookingId}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable UUID bookingId,
            @RequestParam String status) {

        bookingService.updateStatus(bookingId, status);
        return ResponseEntity.noContent().build();
    }
}
