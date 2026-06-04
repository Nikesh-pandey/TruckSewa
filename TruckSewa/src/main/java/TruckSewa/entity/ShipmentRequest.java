package TruckSewa.entity;

import TruckSewa.enums.GoodsType;
import TruckSewa.enums.ShipmentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "shipment_requests")
public class ShipmentRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private User customer;

    private String fromDistrict;
    private String toDistrict;

    private Double weightTonnes;

    @Enumerated(EnumType.STRING)
    private GoodsType goodsType;

    private String goodsDescription;
    private Double goodsValue;

    private LocalDate pickupDate;
    private LocalDate deliveryDeadline;

    @Enumerated(EnumType.STRING)
    private ShipmentStatus requestStatus;

    private LocalDateTime createdAt;
}