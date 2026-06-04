package TruckSewa.entity;

import TruckSewa.enums.TripType;
import TruckSewa.enums.TruckRouteStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "truck_routes")
public class TruckRoute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "truck_id")
    private Truck truck;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    private String fromDistrict;

    private String toDistrict;

    private String currentLocationDistrict;

    private LocalDate departureDate;

    private LocalTime departureTime;

    private Double totalCapacityTonnes;

    private Double availableCapacityTonnes;

    @Enumerated(EnumType.STRING)
    private TripType tripType;

    @Enumerated(EnumType.STRING)
    private TruckRouteStatus routeStatus;

    private LocalDateTime createdAt;
}