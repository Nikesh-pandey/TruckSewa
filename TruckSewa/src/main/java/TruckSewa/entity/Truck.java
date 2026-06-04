package TruckSewa.entity;

import TruckSewa.enums.TruckType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "trucks")
public class Truck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @Column(unique = true, nullable = false)
    private String truckNumber;

    @Enumerated(EnumType.STRING)
    private TruckType truckType;

    private Double capacityTonnes;

    private String baseDistrict;

    private boolean isVerified;

    private boolean isActive;

    private LocalDateTime createdAt;
}