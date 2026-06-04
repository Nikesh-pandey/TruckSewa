package TruckSewa.dto.response.admin;

import TruckSewa.dto.response.truck.TruckRouteResponse;
import TruckSewa.dto.response.customer.ShipmentResponseDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MatchedResultResponse {
private TruckRouteResponse truckRouteResponse;
private ShipmentResponseDto shipmentResponseDto;
}
