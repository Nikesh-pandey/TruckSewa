package TruckSewa.service.truck;

import TruckSewa.dto.request.truck.TruckRequest;
import TruckSewa.dto.response.truck.TruckResponse;

import java.util.List;

public interface TruckProfileService {
    TruckResponse addTruckDetails (TruckRequest truckRequest);
    List<TruckResponse> getMyTrucks();
}
