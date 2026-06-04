package TruckSewa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "booking_price_breakdown")
public class BookingPriceBreakdown {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    private Double terraiKm;
    private Double hillyKm;
    private Double weightTonnes;
    private Double terraiRate;
    private Double hillyRate;
    private Double basePrice;
    private Double returnDiscountPercent;
    private Double returnDiscountAmount;
    private Double discountedBasePrice;
    private Double tollCharge;
    private Double loadingFee;
    private Double unloadingFee;
    private Double insuranceCharge;
    private Double waitingCharge;
    private Double goodsMultiplier;
    private Double truckMultiplier;
    private Double seasonMultiplier;
    private Double subtotal;
    private Double commissionPercent;
    private Double commissionAmount;
    private Double customerFinalPrice;
    private Double truckOwnerPayout;
}