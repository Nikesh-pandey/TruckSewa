package TruckSewa.service.customer;

import TruckSewa.dto.response.customer.CustomerQuoteResponse;
import java.util.List;

public interface CustomerBookingService {
    List<CustomerQuoteResponse> getMyQuotes();
    String acceptQuote(Long bookingId);
    String rejectQuote(Long bookingId);
    String confirmDelivery(Long bookingId);
}