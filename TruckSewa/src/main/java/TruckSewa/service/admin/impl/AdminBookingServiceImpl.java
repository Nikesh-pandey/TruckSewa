package TruckSewa.service.admin.impl;

import TruckSewa.dto.request.admin.ConfirmMatchRequest;
import TruckSewa.dto.response.admin.BookingResponse;
import TruckSewa.entity.Booking;
import TruckSewa.entity.BookingPriceBreakdown;
import TruckSewa.entity.ShipmentRequest;
import TruckSewa.entity.TruckRoute;
import TruckSewa.enums.BookingStatus;
import TruckSewa.enums.PaymentStatus;
import TruckSewa.enums.RouteCase;
import TruckSewa.enums.ShipmentStatus;
import TruckSewa.enums.TruckRouteStatus;
import TruckSewa.repository.BookingPriceBreakdownRepository;
import TruckSewa.repository.BookingRepository;
import TruckSewa.repository.ShipmentRequestRepository;
import TruckSewa.repository.TruckRouteRepository;
import TruckSewa.service.admin.AdminBookingService;
import TruckSewa.service.pricing.PricingService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class AdminBookingServiceImpl implements AdminBookingService {

    private final TruckRouteRepository truckRouteRepository;
    private final ShipmentRequestRepository shipmentRequestRepository;
    private final BookingRepository bookingRepository;
    private final BookingPriceBreakdownRepository bookingPriceBreakdownRepository;
    private final PricingService pricingService;

    @Override
    public BookingResponse confirmMatch(ConfirmMatchRequest request) {

        // Step 1: Get truck route
        TruckRoute truckRoute = truckRouteRepository.findById(request.getTruckRouteId())
                .orElseThrow(() -> new RuntimeException("Truck route not found!"));

        // Step 2: Get shipment request
        ShipmentRequest shipmentRequest = shipmentRequestRepository.findById(request.getShipmentRequestId())
                .orElseThrow(() -> new RuntimeException("Shipment request not found!"));

        // Step 3: Calculate price
        BookingPriceBreakdown breakdown = pricingService.calculatePrice(request);

        // Step 4: Create booking
        Booking booking = new Booking();
        booking.setTruckRoute(truckRoute);
        booking.setShipmentRequest(shipmentRequest);
        booking.setRouteCase(RouteCase.valueOf(request.getRouteCase()));
        booking.setMatchedSegmentFrom(request.getMatchedSegmentFrom());
        booking.setMatchedSegmentTo(request.getMatchedSegmentTo());
        booking.setTruckRouteFrom(truckRoute.getFromDistrict());
        booking.setTruckRouteTo(truckRoute.getToDistrict());
        booking.setShipmentFrom(shipmentRequest.getFromDistrict());
        booking.setShipmentTo(shipmentRequest.getToDistrict());
        booking.setBookingStatus(BookingStatus.MATCHED_BY_ADMIN);
        booking.setPaymentStatus(PaymentStatus.PENDING);
        booking.setTruckOwnerAgreed(false);
        booking.setCustomerAgreed(false);
        booking.setCreatedAt(LocalDateTime.now());

        // Step 5: Save booking
        bookingRepository.save(booking);

        // Step 6: Save price breakdown
        breakdown.setBooking(booking);
        bookingPriceBreakdownRepository.save(breakdown);

        // Step 7: Update statuses
        truckRoute.setRouteStatus(TruckRouteStatus.MATCHED);
        shipmentRequest.setRequestStatus(ShipmentStatus.MATCHED);
        truckRouteRepository.save(truckRoute);
        shipmentRequestRepository.save(shipmentRequest);

        // Step 8: Return response
        return new BookingResponse(
                booking.getId(),
                booking.getTruckRouteFrom(),
                booking.getTruckRouteTo(),
                booking.getShipmentFrom(),
                booking.getShipmentTo(),
                booking.getMatchedSegmentFrom(),
                booking.getMatchedSegmentTo(),
                booking.getRouteCase().name(),
                booking.getBookingStatus().name(),
                breakdown.getCustomerFinalPrice(),
                breakdown.getTruckOwnerPayout(),
                breakdown.getCommissionAmount()
        );
    }
}