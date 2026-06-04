package TruckSewa.dto.request.truck;

import lombok.Data;

@Data
public class TruckRequest {
    private String truckNumber;
    private String truckType;
    private Double capacityTonnes;
    private String baseDistrict;
}