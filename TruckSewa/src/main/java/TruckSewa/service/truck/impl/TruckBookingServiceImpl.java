package TruckSewa.service.truck.impl;

import TruckSewa.dto.response.truck.TruckQuoteResponse;
import TruckSewa.entity.Booking;
import TruckSewa.entity.User;
import TruckSewa.enums.BookingStatus;
import TruckSewa.repository.BookingPriceBreakdownRepository;
import TruckSewa.repository.BookingRepository;
import TruckSewa.service.truck.TruckBookingService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class TruckBookingServiceImpl implements TruckBookingService {

    private final BookingRepository bookingRepository;
    private final BookingPriceBreakdownRepository bookingPriceBreakdownRepository;

    @Override
    public List<TruckQuoteResponse> getMyQuotes() {
        User user = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        List<Booking> bookings = bookingRepository
                .findByTruckRouteOwnerIdAndBookingStatus(
                        user.getId(), BookingStatus.MATCHED_BY_ADMIN);

        List<TruckQuoteResponse> responses = new ArrayList<>();

        for(Booking booking : bookings) {
            var breakdown = bookingPriceBreakdownRepository
                    .findByBookingId(booking.getId());

            responses.add(new TruckQuoteResponse(
                    booking.getId(),
                    booking.getMatchedSegmentFrom(),
                    booking.getMatchedSegmentTo(),
                    booking.getTruckRoute().getDepartureDate().toString(),
                    booking.getTruckRoute().getDepartureTime().toString(),
                    breakdown != null ? breakdown.getTruckOwnerPayout() : 0.0,
                    booking.getBookingStatus().name()
            ));
        }
        return responses;
    }

    @Override
    public String acceptQuote(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        booking.setTruckOwnerAgreed(true);
        booking.setTruckOwnerAgreedAt(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.TRUCK_ACCEPTED);

        if(booking.isCustomerAgreed()) {
            booking.setBookingStatus(BookingStatus.CONFIRMED);
        }

        bookingRepository.save(booking);
        return "Quote accepted successfully!";
    }

    @Override
    public String rejectQuote(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        booking.setTruckOwnerAgreed(false);
        booking.setBookingStatus(BookingStatus.TRUCK_REJECTED);
        bookingRepository.save(booking);
        return "Quote rejected!";
    }

    @Override
    public String startTrip(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        booking.setBookingStatus(BookingStatus.TRIP_STARTED);
        bookingRepository.save(booking);
        return "Trip started!";
    }

    @Override
    public String markDelivered(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        booking.setBookingStatus(BookingStatus.DELIVERED_BY_TRUCK);
        bookingRepository.save(booking);
        return "Marked as delivered!";
    }
}