package TruckSewa.service.truck.impl;


import TruckSewa.dto.request.truck.TruckRequest;
import TruckSewa.dto.response.truck.TruckResponse;
import TruckSewa.entity.Truck;
import TruckSewa.entity.User;
import TruckSewa.enums.TruckType;
import TruckSewa.repository.TruckRepository;
import TruckSewa.service.truck.TruckProfileService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class TruckProfileServiceImpl implements TruckProfileService {
    private final TruckRepository truckRepository;
@Override
    public TruckResponse addTruckDetails (TruckRequest truckRequest) {

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Truck truck = new Truck();
        truck.setOwner(user);
        truck.setTruckNumber(truckRequest.getTruckNumber());
        truck.setTruckType(TruckType.valueOf(truckRequest.getTruckType()));
        truck.setCapacityTonnes(truckRequest.getCapacityTonnes());
        truck.setBaseDistrict(truckRequest.getBaseDistrict());
        truck.setVerified(false);
        truck.setActive(true);
        truck.setCreatedAt(LocalDateTime.now());

        truckRepository.save(truck);

        return new TruckResponse(
                truck.getId(),
                truck.getTruckNumber(),
                truck.getTruckType().name(),
                truck.getCapacityTonnes(),
                truck.getBaseDistrict(),
                truck.getOwner().getName(),
                truck.isVerified(),
                truck.isActive()
        );
    }

@Override
public List<TruckResponse> getMyTrucks(){
    User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    Long ownerId = user.getId();
    List<Truck> truck= truckRepository.findByOwnerId(ownerId);
    List<TruckResponse> responses = new ArrayList<>();

    for(Truck tr:truck){
TruckResponse truckResponse= new TruckResponse(
        tr.getId(),
        tr.getTruckNumber(),
        tr.getTruckType().name(),
        tr.getCapacityTonnes(),
        tr.getBaseDistrict(),
        tr.getOwner().getName(),
        tr.isVerified(),
        tr.isActive()
);
responses.add(truckResponse);

    }
return responses;

}






}
