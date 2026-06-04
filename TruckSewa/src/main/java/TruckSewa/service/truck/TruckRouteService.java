package TruckSewa.service.truck;

import TruckSewa.dto.request.truck.TruckRouteRequest;
import TruckSewa.dto.response.truck.TruckRouteResponse;

import java.util.List;

public interface TruckRouteService {
    TruckRouteResponse addRouteDetail(TruckRouteRequest truckRouteRequest);
    List<TruckRouteResponse> getMyTruckRoute();
}
