package TruckSewa.dto.request.truck;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class TruckRouteRequest {
    private Long truckId;
    private String fromDistrict;
    private String toDistrict;
    private String currentLocationDistrict;
    private LocalDate departureDate;
    private LocalTime departureTime;
    private Double availableCapacityTonnes;
}