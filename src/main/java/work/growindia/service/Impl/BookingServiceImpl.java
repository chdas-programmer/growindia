package work.growindia.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import work.growindia.dto.BookingResponse;
import work.growindia.dto.CreateBookingRequest;
import work.growindia.entity.*;
import work.growindia.repository.*;
import work.growindia.service.BookingService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final WorkerProfileRepository workerRepository;
    private final CustomerProfileRepository customerRepository;
    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository subCategoryRepository;
    private final WorkerBlockedDateRepository blockedDateRepository;

    @Override
    public BookingResponse createBooking(CreateBookingRequest request) {

        WorkerProfile worker = workerRepository.findById(request.workerId())
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        CustomerProfile customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        SubCategory subCategory = subCategoryRepository.findById(request.subCategoryId())
                .orElseThrow(() -> new RuntimeException("SubCategory not found"));

        // Blocked date check
        boolean blocked = blockedDateRepository
                .existsByWorkerProfileIdAndBlockedDate(
                        worker.getId(),
                        request.scheduledDate()
                );

        if (blocked) {
            throw new RuntimeException("Worker is not available on this date");
        }

        // Busy check (active job)
        List<Booking> activeBookings =
                bookingRepository.findActiveBookings(worker.getId());

        if (!activeBookings.isEmpty()) {
            throw new RuntimeException("Worker is currently busy");
        }

        Booking booking = new Booking();
        booking.setWorker(worker);
        booking.setCustomer(customer);
        booking.setCategory(category);
        booking.setSubCategory(subCategory);
        booking.setScheduledDate(request.scheduledDate());
        booking.setScheduledTime(request.scheduledTime());
        booking.setAddress(request.address());
        booking.setNotes(request.notes());

        booking.setTotalPrice(request.totalPrice());
        booking.setAdvanceAmount(request.advanceAmount());
        booking.setRemainingAmount(
                request.totalPrice().subtract(request.advanceAmount())
        );

        booking.setStatus(BookingStatus.PENDING);
        booking.setPaymentStatus(PaymentStatus.PENDING);

        Booking saved = bookingRepository.save(booking);

        return mapToResponse(saved);
    }

    @Override
    public List<BookingResponse> getBookingsByWorker(UUID workerId) {
        return bookingRepository.findByWorkerId(workerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void updateStatus(UUID bookingId, String status) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingStatus.valueOf(status));
    }

    private BookingResponse mapToResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getWorker().getId(),
                booking.getCustomer().getId(),
                booking.getScheduledDate(),
                booking.getScheduledTime(),
                booking.getTotalPrice(),
                booking.getAdvanceAmount(),
                booking.getRemainingAmount(),
                booking.getStatus(),
                booking.getPaymentStatus()
        );
    }
}
