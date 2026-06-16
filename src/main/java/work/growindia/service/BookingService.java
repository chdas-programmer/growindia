package work.growindia.service;

import work.growindia.dto.BookingResponse;
import work.growindia.dto.CreateBookingRequest;

import java.util.List;
import java.util.UUID;

public interface BookingService {

    BookingResponse createBooking(CreateBookingRequest request);

    List<BookingResponse> getBookingsByWorker(UUID workerId);

    void updateStatus(UUID bookingId, String status);
}
