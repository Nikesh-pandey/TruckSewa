package TruckSewa.service.admin;

import TruckSewa.dto.request.admin.ConfirmMatchRequest;
import TruckSewa.entity.BookingPriceBreakdown;

public interface AdminPricingService {
    BookingPriceBreakdown calculatePrice(ConfirmMatchRequest request);
}
