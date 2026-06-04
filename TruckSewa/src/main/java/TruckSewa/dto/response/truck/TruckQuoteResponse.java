package TruckSewa.dto.response.truck;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TruckQuoteResponse {
    private Long bookingId;
    private String matchedSegmentFrom;
    private String matchedSegmentTo;
    private String departureDate;
    private String departureTime;
    private Double truckOwnerPayout;
    private String bookingStatus;
}