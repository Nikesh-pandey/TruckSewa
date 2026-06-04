package TruckSewa.repository;

import TruckSewa.entity.BookingPriceBreakdown;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingPriceBreakdownRepository extends JpaRepository<BookingPriceBreakdown, Long> {
    BookingPriceBreakdown findByBookingId(Long bookingId);
}