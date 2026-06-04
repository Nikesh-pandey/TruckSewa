package TruckSewa.entity;

import TruckSewa.enums.BookingStatus;
import TruckSewa.enums.PaymentStatus;
import TruckSewa.enums.RouteCase;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "truck_route_id")
    private TruckRoute truckRoute;

    @ManyToOne
    @JoinColumn(name = "shipment_request_id")
    private ShipmentRequest shipmentRequest;

    @Enumerated(EnumType.STRING)
    private RouteCase routeCase;

    private String truckRouteFrom;
    private String truckRouteTo;
    private String shipmentFrom;
    private String shipmentTo;
    private String matchedSegmentFrom;
    private String matchedSegmentTo;

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    private boolean truckOwnerAgreed;
    private LocalDateTime truckOwnerAgreedAt;

    private boolean customerAgreed;
    private LocalDateTime customerAgreedAt;

    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
}