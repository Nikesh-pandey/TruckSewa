package TruckSewa.dto.request.customer;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ShipmentRequestDto {
    private String fromDistrict;
    private String toDistrict;
    private Double weightTonnes;
    private String goodsType;
    private String goodsDescription;
    private Double goodsValue;
    private LocalDate pickupDate;
    private LocalDate deliveryDeadline;
}