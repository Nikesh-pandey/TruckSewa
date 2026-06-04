package TruckSewa.dto.response.customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ShipmentResponseDto {
    private Long id;
    private String fromDistrict;
    private String toDistrict;
    private Double weightTonnes;
    private String goodsType;
    private String goodsDescription;
    private String requestStatus;
    private LocalDateTime createdAt;
}