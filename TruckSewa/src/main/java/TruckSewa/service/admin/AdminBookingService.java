package TruckSewa.service.admin;

import TruckSewa.dto.request.admin.ConfirmMatchRequest;
import TruckSewa.dto.response.admin.BookingResponse;

public interface AdminBookingService {
    BookingResponse confirmMatch(ConfirmMatchRequest request);
}