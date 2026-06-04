package TruckSewa.repository;

import TruckSewa.entity.Truck;
import TruckSewa.entity.TruckRoute;
import TruckSewa.entity.User;
import TruckSewa.enums.ShipmentStatus;
import TruckSewa.enums.TruckRouteStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TruckRouteRepository extends JpaRepository<TruckRoute,Long> {

    List<TruckRoute> findByOwnerId(Long ownerId);
List<TruckRoute>findByRouteStatus(TruckRouteStatus status);

}
