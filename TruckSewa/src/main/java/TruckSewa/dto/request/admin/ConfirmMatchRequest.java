package TruckSewa.dto.request.admin;

import lombok.Data;

@Data
public class ConfirmMatchRequest {
    private Long truckRouteId;
    private Long shipmentRequestId;
    private String routeCase;
    private String matchedSegmentFrom;
    private String matchedSegmentTo;
    private Double terraiKm;
    private Double hillyKm;
    private Double tollCharge;
    private Double loadingFee;
    private Double unloadingFee;
    private Double insuranceCharge;
    private Double waitingCharge;
    private Double seasonMultiplier;
    private Double weightTonnes;

}