package TruckSewa.service.admin.impl;


import TruckSewa.dto.response.admin.MatchedResultResponse;
import TruckSewa.dto.response.customer.ShipmentResponseDto;
import TruckSewa.dto.response.truck.TruckRouteResponse;
import TruckSewa.entity.ShipmentRequest;
import TruckSewa.entity.TruckRoute;
import TruckSewa.enums.ShipmentStatus;
import TruckSewa.enums.TruckRouteStatus;
import TruckSewa.repository.ShipmentRequestRepository;
import TruckSewa.repository.TruckRouteRepository;
import TruckSewa.service.admin.AdminMatchingService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class AdminMatchingServiceImpl implements AdminMatchingService {
    private final TruckRouteRepository truckRouteRepository;
private final ShipmentRequestRepository shipmentRequestRepository;
@Override
    public List<TruckRoute> getAllRoute(){
        List<TruckRoute> truckRoute= truckRouteRepository.findByRouteStatus(TruckRouteStatus.UNMATCHED);
        return truckRoute;

    }
@Override
    public List<ShipmentRequest> getAllShipmentRequest(){
List<ShipmentRequest> shipmentRequests=shipmentRequestRepository.findByRequestStatus(ShipmentStatus.UNMATCHED);

return shipmentRequests;


    }



@Override
    public List<MatchedResultResponse> getFullReturnMatches() {
        List<ShipmentRequestRepository.MatchedResultProjection> projections =
                shipmentRequestRepository.findFullReturnMatches();

        List<MatchedResultResponse> responses = new ArrayList<>();

        for(ShipmentRequestRepository.MatchedResultProjection p : projections) {
            TruckRouteResponse truckRouteResponse = new TruckRouteResponse(
                    p.getTruckRouteId(),
                    p.getTruckNumber(),
                    p.getTruckFromDistrict(),
                    p.getTruckToDistrict(),
                    p.getTruckCurrentLocation(),
                    p.getTruckDepartureDate(),
                    p.getTruckDepartureTime(),
                    p.getTruckAvailableCapacity(),
                    p.getTruckRouteStatus()
            );

            ShipmentResponseDto shipmentResponseDto = new ShipmentResponseDto(
                    p.getShipmentId(),
                    p.getShipmentFromDistrict(),
                    p.getShipmentToDistrict(),
                    p.getShipmentWeightTonnes(),
                    p.getShipmentGoodsType(),
                    p.getShipmentGoodsDescription(),
                    p.getShipmentRequestStatus(),
                    null
            );

            responses.add(new MatchedResultResponse(
                    truckRouteResponse,
                    shipmentResponseDto
            ));
        }
        return responses;
    }
@Override
    public List<MatchedResultResponse> findHalfwayDropMatches() {
        List<ShipmentRequestRepository.MatchedResultProjection> projections =
                shipmentRequestRepository.findHalfwayDropMatches();

        List<MatchedResultResponse> responses = new ArrayList<>();

        for(ShipmentRequestRepository.MatchedResultProjection p : projections) {
            TruckRouteResponse truckRouteResponse = new TruckRouteResponse(
                    p.getTruckRouteId(),
                    p.getTruckNumber(),
                    p.getTruckFromDistrict(),
                    p.getTruckToDistrict(),
                    p.getTruckCurrentLocation(),
                    p.getTruckDepartureDate(),
                    p.getTruckDepartureTime(),
                    p.getTruckAvailableCapacity(),
                    p.getTruckRouteStatus()
            );

            ShipmentResponseDto shipmentResponseDto = new ShipmentResponseDto(
                    p.getShipmentId(),
                    p.getShipmentFromDistrict(),
                    p.getShipmentToDistrict(),
                    p.getShipmentWeightTonnes(),
                    p.getShipmentGoodsType(),
                    p.getShipmentGoodsDescription(),
                    p.getShipmentRequestStatus(),
                    null
            );

            responses.add(new MatchedResultResponse(
                    truckRouteResponse,
                    shipmentResponseDto
            ));
        }
        return responses;
    }
@Override
    public List<MatchedResultResponse> findHalfwayPickupMatches() {
        List<ShipmentRequestRepository.MatchedResultProjection> projections =
                shipmentRequestRepository.findHalfwayPickupMatches();

        List<MatchedResultResponse> responses = new ArrayList<>();

        for(ShipmentRequestRepository.MatchedResultProjection p : projections) {
            TruckRouteResponse truckRouteResponse = new TruckRouteResponse(
                    p.getTruckRouteId(),
                    p.getTruckNumber(),
                    p.getTruckFromDistrict(),
                    p.getTruckToDistrict(),
                    p.getTruckCurrentLocation(),
                    p.getTruckDepartureDate(),
                    p.getTruckDepartureTime(),
                    p.getTruckAvailableCapacity(),
                    p.getTruckRouteStatus()
            );

            ShipmentResponseDto shipmentResponseDto = new ShipmentResponseDto(
                    p.getShipmentId(),
                    p.getShipmentFromDistrict(),
                    p.getShipmentToDistrict(),
                    p.getShipmentWeightTonnes(),
                    p.getShipmentGoodsType(),
                    p.getShipmentGoodsDescription(),
                    p.getShipmentRequestStatus(),
                    null
            );

            responses.add(new MatchedResultResponse(
                    truckRouteResponse,
                    shipmentResponseDto
            ));
        }
        return responses;
    }


}
