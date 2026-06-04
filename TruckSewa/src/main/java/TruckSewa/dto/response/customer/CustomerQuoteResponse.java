package TruckSewa.dto.response.customer;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerQuoteResponse {
    private Long bookingId;
    private String matchedSegmentFrom;
    private String matchedSegmentTo;
    private String pickupDate;
    private Double customerFinalPrice;
    private String bookingStatus;
}