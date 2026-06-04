package TruckSewa.service.customer.impl;

import TruckSewa.dto.response.customer.CustomerQuoteResponse;
import TruckSewa.entity.Booking;
import TruckSewa.entity.User;
import TruckSewa.enums.BookingStatus;
import TruckSewa.repository.BookingPriceBreakdownRepository;
import TruckSewa.repository.BookingRepository;
import TruckSewa.service.customer.CustomerBookingService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class CustomerBookingServiceImpl implements CustomerBookingService {

    private final BookingRepository bookingRepository;
    private final BookingPriceBreakdownRepository bookingPriceBreakdownRepository;

    @Override
    public List<CustomerQuoteResponse> getMyQuotes() {
        User user = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        List<Booking> bookings = bookingRepository
                .findByShipmentRequestCustomerIdAndBookingStatus(
                        user.getId(), BookingStatus.MATCHED_BY_ADMIN);

        List<CustomerQuoteResponse> responses = new ArrayList<>();

        for(Booking booking : bookings) {
            var breakdown = bookingPriceBreakdownRepository
                    .findByBookingId(booking.getId());

            responses.add(new CustomerQuoteResponse(
                    booking.getId(),
                    booking.getMatchedSegmentFrom(),
                    booking.getMatchedSegmentTo(),
                    booking.getShipmentRequest().getPickupDate().toString(),
                    breakdown != null ? breakdown.getCustomerFinalPrice() : 0.0,
                    booking.getBookingStatus().name()
            ));
        }
        return responses;
    }

    @Override
    public String acceptQuote(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        booking.setCustomerAgreed(true);
        booking.setCustomerAgreedAt(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.CUSTOMER_ACCEPTED);

        if(booking.isTruckOwnerAgreed()) {
            booking.setBookingStatus(BookingStatus.CONFIRMED);
        }

        bookingRepository.save(booking);
        return "Quote accepted successfully!";
    }

    @Override
    public String rejectQuote(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        booking.setCustomerAgreed(false);
        booking.setBookingStatus(BookingStatus.CUSTOMER_REJECTED);
        bookingRepository.save(booking);
        return "Quote rejected!";
    }

    @Override
    public String confirmDelivery(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        booking.setBookingStatus(BookingStatus.COMPLETED_BY_CUSTOMER);
        booking.setCompletedAt(LocalDateTime.now());
        bookingRepository.save(booking);
        return "Delivery confirmed!";
    }
}