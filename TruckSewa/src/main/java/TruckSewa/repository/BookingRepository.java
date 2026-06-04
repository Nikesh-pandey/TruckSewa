package TruckSewa.repository;

import TruckSewa.entity.Booking;
import TruckSewa.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByTruckRouteOwnerIdAndBookingStatus(
            Long ownerId, BookingStatus status);

    List<Booking> findByShipmentRequestCustomerIdAndBookingStatus(
            Long customerId, BookingStatus status);
}