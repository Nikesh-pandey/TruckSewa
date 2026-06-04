package TruckSewa.dto.response.truck;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TruckResponse {
    private Long id;
    private String truckNumber;
    private String truckType;
    private Double capacityTonnes;
    private String baseDistrict;
    private String ownerName;
    private boolean isVerified;
    private boolean isActive;
}