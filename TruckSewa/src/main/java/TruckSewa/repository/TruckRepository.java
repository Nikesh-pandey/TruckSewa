package TruckSewa.repository;

import TruckSewa.entity.Truck;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TruckRepository extends JpaRepository<Truck,Long> {
    Optional<Truck> findByIdAndOwnerId(Long truckId, Long ownerId);
List<Truck> findByOwnerId(Long ownerId);

}
