package TruckSewa.service.customer;

import TruckSewa.dto.request.customer.ShipmentRequestDto;
import TruckSewa.dto.response.customer.ShipmentResponseDto;

import java.util.List;

public interface CustomerShipmentService {
    ShipmentResponseDto postShipmentRequest(ShipmentRequestDto shipmentRequestDto);
    List<ShipmentResponseDto> getMyshipment();
}
