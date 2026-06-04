package TruckSewa.dto.response.truck;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
public class TruckRouteResponse {
    private Long id;
    private String truckNumber;
    private String fromDistrict;
    private String toDistrict;
    private String currentLocationDistrict;
    private LocalDate departureDate;
    private LocalTime departureTime;
    private Double availableCapacityTonnes;
    private String routeStatus;
}