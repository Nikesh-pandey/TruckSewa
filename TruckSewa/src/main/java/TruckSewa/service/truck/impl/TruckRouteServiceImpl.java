package TruckSewa.service.truck.impl;

import TruckSewa.dto.request.truck.TruckRouteRequest;
import TruckSewa.dto.response.truck.TruckRouteResponse;
import TruckSewa.entity.Truck;
import TruckSewa.entity.TruckRoute;
import TruckSewa.entity.User;
import TruckSewa.enums.TripType;
import TruckSewa.enums.TruckRouteStatus;
import TruckSewa.repository.TruckRepository;
import TruckSewa.repository.TruckRouteRepository;
import TruckSewa.service.truck.TruckRouteService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class TruckRouteServiceImpl implements TruckRouteService {

        private final TruckRouteRepository truckRouteRepository;
        private final TruckRepository truckRepository;

        @Override
        public TruckRouteResponse addRouteDetail(TruckRouteRequest truckRouteRequest){

            User user= (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            Truck truck=truckRepository.findByIdAndOwnerId(truckRouteRequest.getTruckId(), user.getId())
                    .orElseThrow(()-> new RuntimeException("Didnot find with this Owner id"));
            TruckRoute truckRoute= new TruckRoute();
            truckRoute.setTruck(truck);
            truckRoute.setOwner(user);
            truckRoute.setFromDistrict(truckRouteRequest.getFromDistrict());
            truckRoute.setToDistrict(truckRouteRequest.getToDistrict());
            truckRoute.setCurrentLocationDistrict(  truckRouteRequest.getCurrentLocationDistrict());
            truckRoute.setDepartureDate(truckRouteRequest.getDepartureDate());
            truckRoute.setDepartureTime(truckRouteRequest.getDepartureTime());
            truckRoute.setAvailableCapacityTonnes(truckRouteRequest.getAvailableCapacityTonnes());
            truckRoute.setTripType(TripType.RETURN_TRIP);
            truckRoute.setRouteStatus(TruckRouteStatus.UNMATCHED);
            truckRoute.setTotalCapacityTonnes(truck.getCapacityTonnes());
            truckRoute.setCreatedAt(LocalDateTime.now());
            truckRouteRepository.save(truckRoute);

            return new TruckRouteResponse(
                    truckRoute.getId(),
                    truck.getTruckNumber(),
                    truckRoute.getFromDistrict(),
                    truckRoute.getToDistrict(),
                    truckRoute.getCurrentLocationDistrict(),
                    truckRoute.getDepartureDate(),
                    truckRoute.getDepartureTime(),
                    truckRoute.getAvailableCapacityTonnes(),
                    truckRoute.getRouteStatus().name()
            );

        }
@Override
    public List<TruckRouteResponse> getMyTruckRoute() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long ownerId = user.getId();

        List<TruckRoute> truckRoutes = truckRouteRepository.findByOwnerId(ownerId);
        List<TruckRouteResponse> responses = new ArrayList<>();

        for(TruckRoute trRoute : truckRoutes) {
            TruckRouteResponse response = new TruckRouteResponse(
                    trRoute.getId(),
                    trRoute.getTruck().getTruckNumber(),
                    trRoute.getFromDistrict(),
                    trRoute.getToDistrict(),
                    trRoute.getCurrentLocationDistrict(),
                    trRoute.getDepartureDate(),
                    trRoute.getDepartureTime(),
                    trRoute.getAvailableCapacityTonnes(),
                    trRoute.getRouteStatus().name()
            );
            responses.add(response);
        }

        return responses;


        }



    }


