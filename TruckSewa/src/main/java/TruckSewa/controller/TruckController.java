package TruckSewa.controller;
import TruckSewa.dto.request.truck.TruckRequest;
import TruckSewa.dto.request.truck.TruckRouteRequest;
import TruckSewa.dto.response.truck.TruckQuoteResponse;
import TruckSewa.dto.response.truck.TruckResponse;
import TruckSewa.dto.response.truck.TruckRouteResponse;
import TruckSewa.service.truck.TruckBookingService;
import TruckSewa.service.truck.TruckProfileService;
import TruckSewa.service.truck.TruckRouteService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/truck")
@AllArgsConstructor
public class TruckController {

    private final TruckProfileService truckProfileService;
    private final TruckRouteService truckRouteService;

    @PostMapping("/add-truck")
    public ResponseEntity<TruckResponse> addTruck(@RequestBody TruckRequest truckRequest) {
        TruckResponse response = truckProfileService.addTruckDetails(truckRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/post-route")
    public ResponseEntity<TruckRouteResponse> postRoute(@RequestBody TruckRouteRequest truckRouteRequest) {
        TruckRouteResponse response = truckRouteService.addRouteDetail(truckRouteRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my-trucks")
    public ResponseEntity<List<TruckResponse>> getMyTrucks() {
        List<TruckResponse> response = truckProfileService.getMyTrucks();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my-trips")
    public ResponseEntity<List<TruckRouteResponse>> getMyTrips() {
        List<TruckRouteResponse> response = truckRouteService.getMyTruckRoute();
        return ResponseEntity.ok(response);
    }


    private final TruckBookingService truckBookingService;

    @GetMapping("/my-quotes")
    public ResponseEntity<List<TruckQuoteResponse>> getMyQuotes() {
        return ResponseEntity.ok(truckBookingService.getMyQuotes());
    }

    @PutMapping("/accept-quote/{bookingId}")
    public ResponseEntity<String> acceptQuote(@PathVariable Long bookingId) {
        return ResponseEntity.ok(truckBookingService.acceptQuote(bookingId));
    }

    @PutMapping("/reject-quote/{bookingId}")
    public ResponseEntity<String> rejectQuote(@PathVariable Long bookingId) {
        return ResponseEntity.ok(truckBookingService.rejectQuote(bookingId));
    }

    @PutMapping("/start-trip/{bookingId}")
    public ResponseEntity<String> startTrip(@PathVariable Long bookingId) {
        return ResponseEntity.ok(truckBookingService.startTrip(bookingId));
    }

    @PutMapping("/delivered/{bookingId}")
    public ResponseEntity<String> markDelivered(@PathVariable Long bookingId) {
        return ResponseEntity.ok(truckBookingService.markDelivered(bookingId));
    }
}