package TruckSewa.service.truck;

import TruckSewa.dto.response.truck.TruckQuoteResponse;
import java.util.List;

public interface TruckBookingService {
    List<TruckQuoteResponse> getMyQuotes();
    String acceptQuote(Long bookingId);
    String rejectQuote(Long bookingId);
    String startTrip(Long bookingId);
    String markDelivered(Long bookingId);
}