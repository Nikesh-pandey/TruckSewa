package TruckSewa.controller;


import TruckSewa.dto.request.admin.ConfirmMatchRequest;
import TruckSewa.dto.response.admin.BookingResponse;
import TruckSewa.dto.response.admin.MatchedResultResponse;
import TruckSewa.entity.ShipmentRequest;
import TruckSewa.entity.TruckRoute;
import TruckSewa.service.admin.AdminBookingService;
import TruckSewa.service.admin.AdminMatchingService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@AllArgsConstructor
public class AdminController {

    private final AdminMatchingService adminMatchingService;
private final AdminBookingService adminBookingService;
    @GetMapping("/unmatched-routes")
    public ResponseEntity<List<TruckRoute>> getUnmatchedRoutes() {
        return ResponseEntity.ok(adminMatchingService.getAllRoute());
    }

    @GetMapping("/unmatched-shipments")
    public ResponseEntity<List<ShipmentRequest>> getUnmatchedShipments() {
        return ResponseEntity.ok(adminMatchingService.getAllShipmentRequest());
    }


    @GetMapping("/full-return-matches")
    public ResponseEntity<List<MatchedResultResponse>> getFullReturnMatches() {
        return ResponseEntity.ok(adminMatchingService.getFullReturnMatches());
    }

    @GetMapping("/halfway-drop-matches")
    public ResponseEntity<List<MatchedResultResponse>> getHalfwayDropMatches() {
        return ResponseEntity.ok(adminMatchingService.findHalfwayDropMatches());
    }

    @GetMapping("/halfway-pickup-matches")
    public ResponseEntity<List<MatchedResultResponse>> getHalfwayPickupMatches() {
        return ResponseEntity.ok(adminMatchingService.findHalfwayPickupMatches());
    }
    @PostMapping("/confirm-match")
    public ResponseEntity<BookingResponse> confirmMatch(@RequestBody ConfirmMatchRequest request) {
        return ResponseEntity.ok(adminBookingService.confirmMatch(request));
    }
}