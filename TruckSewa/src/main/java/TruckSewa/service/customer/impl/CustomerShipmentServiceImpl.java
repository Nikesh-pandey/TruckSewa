package TruckSewa.service.customer.impl;

import TruckSewa.dto.request.customer.ShipmentRequestDto;
import TruckSewa.dto.response.customer.ShipmentResponseDto;
import TruckSewa.entity.ShipmentRequest;
import TruckSewa.entity.User;
import TruckSewa.enums.GoodsType;
import TruckSewa.enums.ShipmentStatus;
import TruckSewa.repository.ShipmentRequestRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import TruckSewa.service.customer.CustomerShipmentService;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class CustomerShipmentServiceImpl implements CustomerShipmentService {


    private final ShipmentRequestRepository shipmentRequestRepository;

    @Override
    public ShipmentResponseDto postShipmentRequest(ShipmentRequestDto shipmentRequestDto){
        ShipmentRequest shipmentRequest= new ShipmentRequest();
        User user= (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        shipmentRequest.setCustomer(user);
        shipmentRequest.setFromDistrict(shipmentRequestDto.getFromDistrict());
        shipmentRequest.setToDistrict(shipmentRequestDto.getToDistrict());
        shipmentRequest.setWeightTonnes(shipmentRequestDto.getWeightTonnes());
        shipmentRequest.setGoodsType(GoodsType.valueOf(shipmentRequestDto.getGoodsType()));
        shipmentRequest.setGoodsDescription(shipmentRequestDto.getGoodsDescription());
        shipmentRequest.setGoodsValue(shipmentRequestDto.getGoodsValue());
        shipmentRequest.setPickupDate(shipmentRequestDto.getPickupDate());
        shipmentRequest.setRequestStatus(ShipmentStatus.UNMATCHED);
        shipmentRequest.setDeliveryDeadline(shipmentRequestDto.getDeliveryDeadline());
        shipmentRequestRepository.save(shipmentRequest);
        return  new ShipmentResponseDto(
                shipmentRequest.getId(),
                shipmentRequest.getFromDistrict(),
                shipmentRequest.getToDistrict(),
                shipmentRequest.getWeightTonnes(),
                shipmentRequest.getGoodsType().toString(),
                shipmentRequest.getGoodsDescription(),
                shipmentRequest.getRequestStatus().toString(),
                shipmentRequest.getCreatedAt()

        );

    }
@Override
    public List<ShipmentResponseDto> getMyshipment(){
        User user= (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
List<ShipmentRequest> shipmentRequest=shipmentRequestRepository.findByCustomerId(user.getId());
List<ShipmentResponseDto> shipmentResponseDtos= new ArrayList<>();
for(ShipmentRequest request:shipmentRequest){
    ShipmentResponseDto shipmentResponseDto=new ShipmentResponseDto(
            request.getId(),
    request.getFromDistrict(),
    request.getToDistrict(),
    request.getWeightTonnes(),
    request.getGoodsType().toString(),
    request.getGoodsDescription(),
    request.getRequestStatus().toString(),
    request.getCreatedAt());
    shipmentResponseDtos.add(shipmentResponseDto);
}

return shipmentResponseDtos;
    }


}