package TruckSewa.repository;

import TruckSewa.dto.response.admin.MatchedResultResponse;
import TruckSewa.entity.ShipmentRequest;
import TruckSewa.enums.ShipmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ShipmentRequestRepository extends JpaRepository<ShipmentRequest,Long> {
List<ShipmentRequest> findByCustomerId(Long customerId);
    List<ShipmentRequest> findByRequestStatus(ShipmentStatus status);

    public interface MatchedResultProjection {

        // Truck Route fields
        Long getTruckRouteId();
        String getTruckFromDistrict();
        String getTruckToDistrict();
        String getTruckCurrentLocation();
        LocalDate getTruckDepartureDate();
        LocalTime getTruckDepartureTime();
        Double getTruckTotalCapacity();
        Double getTruckAvailableCapacity();
        String getTruckRouteStatus();
        String getTruckNumber();
        String getTruckOwnerName();

        // Shipment fields
        Long getShipmentId();
        String getShipmentFromDistrict();
        String getShipmentToDistrict();
        Double getShipmentWeightTonnes();
        String getShipmentGoodsType();
        String getShipmentGoodsDescription();
        Double getShipmentGoodsValue();
        LocalDate getShipmentPickupDate();
        LocalDate getShipmentDeliveryDeadline();
        String getShipmentRequestStatus();
        String getShipmentCustomerName();
    }

    @Query(
            nativeQuery = true,
            value = """
        SELECT 
            tr.id as truckRouteId,
            tr.from_district as truckFromDistrict,
            tr.to_district as truckToDistrict,
            tr.current_location_district as truckCurrentLocation,
            tr.departure_date as truckDepartureDate,
            tr.departure_time as truckDepartureTime,
            tr.total_capacity_tonnes as truckTotalCapacity,
            tr.available_capacity_tonnes as truckAvailableCapacity,
            tr.route_status as truckRouteStatus,
            t.truck_number as truckNumber,
            u1.name as truckOwnerName,
            sr.id as shipmentId,
            sr.from_district as shipmentFromDistrict,
            sr.to_district as shipmentToDistrict,
            sr.weight_tonnes as shipmentWeightTonnes,
            sr.goods_type as shipmentGoodsType,
            sr.goods_description as shipmentGoodsDescription,
            sr.goods_value as shipmentGoodsValue,
            sr.pickup_date as shipmentPickupDate,
            sr.delivery_deadline as shipmentDeliveryDeadline,
            sr.request_status as shipmentRequestStatus,
            u2.name as shipmentCustomerName
        FROM truck_routes tr
        JOIN trucks t ON tr.truck_id = t.id
        JOIN users u1 ON tr.owner_id = u1.id
        JOIN shipment_requests sr 
            ON tr.from_district = sr.from_district
            AND tr.to_district = sr.to_district
        JOIN users u2 ON sr.customer_id = u2.id
        WHERE tr.route_status = 'UNMATCHED'
        AND sr.request_status = 'UNMATCHED'
    """
    )
    List<MatchedResultProjection> findFullReturnMatches();



    @Query(
            nativeQuery = true,
            value = """
        SELECT 
            tr.id as truckRouteId,
            tr.from_district as truckFromDistrict,
            tr.to_district as truckToDistrict,
            tr.current_location_district as truckCurrentLocation,
            tr.departure_date as truckDepartureDate,
            tr.departure_time as truckDepartureTime,
            tr.total_capacity_tonnes as truckTotalCapacity,
            tr.available_capacity_tonnes as truckAvailableCapacity,
            tr.route_status as truckRouteStatus,
            t.truck_number as truckNumber,
            u1.name as truckOwnerName,
            sr.id as shipmentId,
            sr.from_district as shipmentFromDistrict,
            sr.to_district as shipmentToDistrict,
            sr.weight_tonnes as shipmentWeightTonnes,
            sr.goods_type as shipmentGoodsType,
            sr.goods_description as shipmentGoodsDescription,
            sr.goods_value as shipmentGoodsValue,
            sr.pickup_date as shipmentPickupDate,
            sr.delivery_deadline as shipmentDeliveryDeadline,
            sr.request_status as shipmentRequestStatus,
            u2.name as shipmentCustomerName
        FROM truck_routes tr
        JOIN trucks t ON tr.truck_id = t.id
        JOIN users u1 ON tr.owner_id = u1.id
        JOIN shipment_requests sr 
            ON tr.from_district = sr.from_district
            AND tr.to_district != sr.to_district
        JOIN users u2 ON sr.customer_id = u2.id
        WHERE tr.route_status = 'UNMATCHED'
        AND sr.request_status = 'UNMATCHED'
    """
    )
    List<MatchedResultProjection> findHalfwayDropMatches();

    @Query(
            nativeQuery = true,
            value = """
        SELECT 
            tr.id as truckRouteId,
            tr.from_district as truckFromDistrict,
            tr.to_district as truckToDistrict,
            tr.current_location_district as truckCurrentLocation,
            tr.departure_date as truckDepartureDate,
            tr.departure_time as truckDepartureTime,
            tr.total_capacity_tonnes as truckTotalCapacity,
            tr.available_capacity_tonnes as truckAvailableCapacity,
            tr.route_status as truckRouteStatus,
            t.truck_number as truckNumber,
            u1.name as truckOwnerName,
            sr.id as shipmentId,
            sr.from_district as shipmentFromDistrict,
            sr.to_district as shipmentToDistrict,
            sr.weight_tonnes as shipmentWeightTonnes,
            sr.goods_type as shipmentGoodsType,
            sr.goods_description as shipmentGoodsDescription,
            sr.goods_value as shipmentGoodsValue,
            sr.pickup_date as shipmentPickupDate,
            sr.delivery_deadline as shipmentDeliveryDeadline,
            sr.request_status as shipmentRequestStatus,
            u2.name as shipmentCustomerName
        FROM truck_routes tr
        JOIN trucks t ON tr.truck_id = t.id
        JOIN users u1 ON tr.owner_id = u1.id
        JOIN shipment_requests sr 
            ON tr.from_district != sr.from_district
            AND tr.to_district = sr.to_district
        JOIN users u2 ON sr.customer_id = u2.id
        WHERE tr.route_status = 'UNMATCHED'
        AND sr.request_status = 'UNMATCHED'
    """
    )
    List<MatchedResultProjection> findHalfwayPickupMatches();
}
