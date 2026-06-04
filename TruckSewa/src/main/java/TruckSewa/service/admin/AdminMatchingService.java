package TruckSewa.service.admin;

import TruckSewa.dto.response.admin.MatchedResultResponse;
import TruckSewa.entity.ShipmentRequest;
import TruckSewa.entity.TruckRoute;

import java.util.List;

public interface AdminMatchingService {
    public List<TruckRoute> getAllRoute();
    List<ShipmentRequest> getAllShipmentRequest();
    List<MatchedResultResponse> getFullReturnMatches();
    List<MatchedResultResponse> findHalfwayDropMatches();
    List<MatchedResultResponse> findHalfwayPickupMatches();
}
