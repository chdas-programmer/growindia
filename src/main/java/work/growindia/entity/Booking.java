package work.growindia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(
        name = "bookings",
        indexes = {
                @Index(name = "idx_booking_worker", columnList = "worker_id"),
                @Index(name = "idx_booking_customer", columnList = "customer_id"),
                @Index(name = "idx_booking_date", columnList = "scheduled_date"),
                @Index(name = "idx_booking_status", columnList = "status")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends BaseEntity {

    /* ========================
       RELATIONS
       ======================== */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerProfile customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id", nullable = false)
    private WorkerProfile worker;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_category_id", nullable = false)
    private SubCategory subCategory;


    /* ========================
       SCHEDULING
       ======================== */

    @Column(name = "scheduled_date", nullable = false)
    private LocalDate scheduledDate;

    @Column(name = "scheduled_time", nullable = false)
    private LocalTime scheduledTime;


    /* ========================
       ADDRESS & NOTES
       ======================== */

    @Column(nullable = false, length = 500)
    private String address;

    @Column(length = 1000)
    private String notes;


    /* ========================
       PAYMENT DETAILS
       ======================== */

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal advanceAmount;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal remainingAmount;


    /* ========================
       STATUS TRACKING
       ======================== */

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private BookingStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PaymentStatus paymentStatus;


    /* ========================
       ACTUAL SERVICE TRACKING
       ======================== */

    private LocalDateTime actualStartTime;

    private LocalDateTime actualEndTime;

    @Column(length = 500)
    private String cancellationReason;
}
