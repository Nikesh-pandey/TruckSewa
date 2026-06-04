package TruckSewa.dto.response.admin;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private String truckRouteFrom;
    private String truckRouteTo;
    private String shipmentFrom;
    private String shipmentTo;
    private String matchedSegmentFrom;
    private String matchedSegmentTo;
    private String routeCase;
    private String bookingStatus;
    private Double customerFinalPrice;
    private Double truckOwnerPayout;
    private Double commissionAmount;
}