package TruckSewa.service.pricing;

import TruckSewa.dto.request.admin.ConfirmMatchRequest;
import TruckSewa.entity.BookingPriceBreakdown;

public interface PricingService {
    BookingPriceBreakdown calculatePrice(ConfirmMatchRequest request);
}
